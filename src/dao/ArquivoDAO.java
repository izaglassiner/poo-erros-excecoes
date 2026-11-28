package dao;

import model.Aluno;
import model.Area;
import model.Concluinte;
import model.Curso;
import model.Ingressante;
import model.Salvavel;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;


public class ArquivoDAO {

    private static final String NOME_ARQUIVO = "dados.txt";

    public static void salvar(List<Salvavel> objetos) throws IOException {

        try (BufferedWriter arq = new BufferedWriter(new FileWriter(NOME_ARQUIVO))) {
            for (Salvavel s : objetos) {
                arq.write(s.gerarLinha());
                arq.newLine();
            }
        }
    }

    public static void carregar(Map<String, Area> areas, Map<String, Curso> cursos,
                                Map<String, Aluno> alunos) throws IOException {
        int numeroLinha = 0;

        try (BufferedReader arq = new BufferedReader(new FileReader(NOME_ARQUIVO))) {
            String linha;
            String[] dados;

            while ((linha = arq.readLine()) != null) {
                numeroLinha++;

                if (!linha.trim().isEmpty()) {
                    dados = linha.split(";", -1);

                    if (dados[0].equals("AREA")) {
                        carregarArea(dados, areas);
                    } else if (dados[0].equals("CURSO")) {
                        carregarCurso(dados, areas, cursos);
                    } else if (dados[0].equals("INGRESSANTE")) {
                        carregarIngressante(dados, cursos, alunos);
                    } else if (dados[0].equals("CONCLUINTE")) {
                        carregarConcluinte(dados, cursos, alunos);
                    } else {
                        throw new IllegalArgumentException("Tipo de registro desconhecido: " + dados[0]);
                    }
                }
            }

        } catch (FileNotFoundException e) {
            // Primeira execução. Arquivo não existe.
        } catch (IllegalArgumentException e) {
            throw new IOException("Erro na linha " + numeroLinha + " do arquivo " + NOME_ARQUIVO + ": " + e.getMessage());
        }
    }

    private static void carregarArea(String[] dados, Map<String, Area> areas) {
        verificarQuantidadeCampos(dados, 3);

        String codigo = dados[1];
        String nome = dados[2];

        if (areas.containsKey(codigo)) {
            throw new IllegalArgumentException("Área repetida: " + codigo);
        }
        areas.put(codigo, new Area(nome, codigo));
    }

    private static void carregarCurso(String[] dados, Map<String, Area> areas, Map<String, Curso> cursos) {
        verificarQuantidadeCampos(dados, 4);

        String codigo = dados[1];
        String nome = dados[2];
        String codigoArea = dados[3];

        if (cursos.containsKey(codigo)) {
            throw new IllegalArgumentException("Curso repetido: " + codigo);
        }

        Area area = areas.get(codigoArea);
        if (area == null) {
            throw new IllegalArgumentException("Área não encontrada: " + codigoArea);
        }

        Curso curso = new Curso(codigo, nome);
        area.adicionarCurso(curso);
        cursos.put(codigo, curso);
    }

    private static void carregarIngressante(String[] dados, Map<String, Curso> cursos, Map<String, Aluno> alunos) {
        verificarQuantidadeCampos(dados, 6);

        String matricula = dados[1];
        String nome = dados[2];
        boolean respondeu = converterBooleano(dados[3]);
        int semestre = Integer.parseInt(dados[4]);
        String codigoCurso = dados[5];

        Ingressante ingressante = new Ingressante(nome, matricula, semestre);
        if (respondeu) {
            ingressante.cadastrarResposta();
        }

        adicionarAluno(ingressante, codigoCurso, cursos, alunos);
    }

    private static void carregarConcluinte(String[] dados, Map<String, Curso> cursos, Map<String, Aluno> alunos) {
        verificarQuantidadeCampos(dados, 8);

        String matricula = dados[1];
        String nome = dados[2];
        boolean respondeu = converterBooleano(dados[3]);
        boolean presente = converterBooleano(dados[4]);
        double notaGeral = Double.parseDouble(dados[5]);
        double notaEspecifica = Double.parseDouble(dados[6]);
        String codigoCurso = dados[7];

        Concluinte concluinte = new Concluinte(nome, matricula);
        if (respondeu) {
            concluinte.cadastrarResposta();
        }
        if (presente) {
            concluinte.cadastrarProva(notaGeral, notaEspecifica);
        }

        adicionarAluno(concluinte, codigoCurso, cursos, alunos);
    }

    private static void adicionarAluno(Aluno aluno, String codigoCurso,
                                       Map<String, Curso> cursos, Map<String, Aluno> alunos) {
        if (alunos.containsKey(aluno.getMatricula())) {
            throw new IllegalArgumentException("Matrícula repetida: " + aluno.getMatricula());
        }

        Curso curso = cursos.get(codigoCurso);
        if (curso == null) {
            throw new IllegalArgumentException("Curso não encontrado: " + codigoCurso);
        }

        curso.adicionarAluno(aluno);
        alunos.put(aluno.getMatricula(), aluno);
    }

    private static void verificarQuantidadeCampos(String[] dados, int quantidade) {
        if (dados.length != quantidade) {
            throw new IllegalArgumentException("Quantidade inválida de campos.");
        }
    }

    private static boolean converterBooleano(String texto) {
        if (texto.equals("true")) {
            return true;
        } else if (texto.equals("false")) {
            return false;
        } else {
            throw new IllegalArgumentException("Valor lógico inválido: " + texto);
        }
    }
}
