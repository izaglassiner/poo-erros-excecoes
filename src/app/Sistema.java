package app;

import dao.ArquivoDAO;
import model.Aluno;
import model.Area;
import model.CadastroDuplicadoException;
import model.ComparaCursoPorMedia;
import model.Curso;
import model.ItemNaoEncontradoException;
import model.Salvavel;
import view.Entrada;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class Sistema {
    private Map<String, Area> areas;
    private Map<String, Curso> cursos;
    private Map<String, Aluno> alunos;

    public Sistema() {
        this.areas = new LinkedHashMap<>();
        this.cursos = new LinkedHashMap<>();
        this.alunos = new LinkedHashMap<>();
    }

    public void cadastrarArea(Area a) throws CadastroDuplicadoException {
        if (this.areas.containsKey(a.getCodigo())) {
            throw new CadastroDuplicadoException("já existe uma área cadastrada com o código " + a.getCodigo() + ".");
        }
        this.areas.put(a.getCodigo(), a);
    }

    public void cadastrarCurso(Curso c, Area a) throws CadastroDuplicadoException {
        if (this.cursos.containsKey(c.getCodigo())) {
            throw new CadastroDuplicadoException("já existe um curso cadastrado com o código " + c.getCodigo() + ".");
        }
        this.cursos.put(c.getCodigo(), c);
        a.adicionarCurso(c);
    }

    public void cadastrarAluno(Aluno a, Curso c) throws CadastroDuplicadoException {
        if (this.alunos.containsKey(a.getMatricula())) {
            throw new CadastroDuplicadoException("já existe um aluno cadastrado com a matrícula " + a.getMatricula() + ".");
        }
        this.alunos.put(a.getMatricula(), a);
        c.adicionarAluno(a);
    }

    public void listarResultados(int conceito) throws IllegalArgumentException {
        if (conceito < 1 || conceito > 5) {
            throw new IllegalArgumentException("conceito inválido. Digite um valor entre 1 e 5.");
        }

        List<Curso> lista = new ArrayList<>();
        for (Curso c : this.cursos.values()) {
            if (c.calcularConceito() == conceito) {
                lista.add(c);
            }
        }
        Collections.sort(lista);

        Entrada.imprimirTituloConceito(conceito);

        if (lista.isEmpty()) {
            Entrada.imprimirNenhumCursoConceito(conceito);
        } else {
            for (Curso c : lista) {
                Entrada.imprimirCursoComConceito(c, c.getArea());
            }
        }
    }

    public void listarResultados(String nomeArea) {
        Area area = null;

        for (Area a : this.areas.values()) {
            if (a.getNome().equals(nomeArea)) {
                area = a;
                break;
            }
        }

        if (area == null || area.getCursos().isEmpty()) {
            Entrada.imprimirNenhumCursoNaArea(nomeArea);
        } else {
            List<Curso> lista = new ArrayList<>(area.getCursos());
            Collections.sort(lista, new ComparaCursoPorMedia());

            Entrada.imprimirTituloArea(area);
            for (Curso c : lista) {
                Entrada.imprimirConceitoDoCurso(c);
            }
        }
    }

    public void listarAlunosIrregulares() {
        List<Aluno> lista = new ArrayList<>();

        for (Aluno a : this.alunos.values()) {
            if (!a.regular()) {
                lista.add(a);
            }
        }
        Collections.sort(lista);

        Entrada.imprimirTituloIrregulares();
        for (Aluno a : lista) {
            Entrada.imprimirAlunoIrregular(a, a.getCurso());
        }
    }


    // Persistência

    public void salvarDados() throws IOException {
        List<Salvavel> objetos = new ArrayList<>();
        objetos.addAll(this.areas.values());
        objetos.addAll(this.cursos.values());
        objetos.addAll(this.alunos.values());

        ArquivoDAO.salvar(objetos);
    }

    public void carregarDados() throws IOException {
        Map<String, Area> novasAreas = new LinkedHashMap<>();
        Map<String, Curso> novosCursos = new LinkedHashMap<>();
        Map<String, Aluno> novosAlunos = new LinkedHashMap<>();

        ArquivoDAO.carregar(novasAreas, novosCursos, novosAlunos);

        this.areas = novasAreas;
        this.cursos = novosCursos;
        this.alunos = novosAlunos;
    }

    // Getters

    public Collection<Area> getAreas(){
        return this.areas.values();
    }

    public Collection<Curso> getCursos(){
        return this.cursos.values();
    }

    public Collection<Aluno> getAlunos(){
        return this.alunos.values();
    }

    public Area buscarArea(String codigo) throws ItemNaoEncontradoException {
        Area encontrada = this.areas.get(codigo);
        if (encontrada == null) {
            throw new ItemNaoEncontradoException("área não encontrada.");
        }
        return encontrada;
    }

    public Curso buscarCurso(String codigo) throws ItemNaoEncontradoException {
        Curso encontrado = this.cursos.get(codigo);
        if (encontrado == null) {
            throw new ItemNaoEncontradoException("curso não encontrado.");
        }
        return encontrado;
    }

    public Aluno buscarAluno(String matricula) throws ItemNaoEncontradoException {
        Aluno encontrado = this.alunos.get(matricula);
        if (encontrado == null) {
            throw new ItemNaoEncontradoException("aluno não encontrado.");
        }
        return encontrado;
    }
}
