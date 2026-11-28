package model;

import java.util.ArrayList;
import java.util.List;


public class Curso implements Comparable<Curso>, Salvavel {
    private String codigo;
    private String nome;
    private List<Aluno> alunos;
    private Area area;

    public Curso(String codigo, String nome) throws IllegalArgumentException {
        Validador.validarTexto(nome, "nome do curso");
        Validador.validarTexto(codigo, "código do curso");

        this.codigo = codigo;
        this.nome = nome;
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno a) {
        this.alunos.add(a);
        a.setCurso(this);
    }

    public double calcularMedia() {
        double soma = 0;
        int cont = 0;

        for (Aluno a : this.alunos) {
            if (a instanceof Concluinte c) {
                soma += c.calcularNota();
                cont++;
            }
        }
        if (cont == 0) {
            return 0.0;
        }
        return soma / cont;
    }

    public int calcularConceito() {
        double media = this.calcularMedia();

        if (media < 2.0) {
            return 1;
        } else if (media < 4.0) {
            return 2;
        } else if (media < 6.0) {
            return 3;
        } else if (media < 8.0) {
            return 4;
        } else {
            return 5;
        }
    }

    public List<Ingressante> ingressantes() {
        List<Ingressante> lista = new ArrayList<>();

        for (Aluno a : this.alunos) {
            if (a instanceof Ingressante i) {
                lista.add(i);
            }
        }
        return lista;
    }

    public List<Ingressante> ingressantes(int semestre) {
        List<Ingressante> lista = new ArrayList<>();

        for (Ingressante i : this.ingressantes()) {
            if (i.getSemIngresso() == semestre) {
                lista.add(i);
            }
        }
        return lista;
    }

    public int compareTo(Curso c) {
        int resultado = this.nome.compareTo(c.getNome());

        if (resultado == 0) {
            resultado = this.codigo.compareTo(c.getCodigo());
        }
        return resultado;
    }

    public String gerarLinha() {
        return "CURSO;" + this.codigo + ";" + this.nome + ";" + this.area.getCodigo();
    }

    public String toString() {
        return this.nome + " (" + this.codigo + ")";
    }

    public String getNome() {
        return this.nome;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public List<Aluno> getAlunos() {
        return this.alunos;
    }

    public Area getArea() {
        return this.area;
    }

    public void setArea(Area area) {
        this.area = area;
    }
}
