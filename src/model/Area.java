package model;

import java.util.ArrayList;
import java.util.List;

public class Area implements Salvavel {
    private String nome;
    private String codigo;
    private List<Curso> cursos;

    public Area(String nome, String codigo) throws IllegalArgumentException {
        Validador.validarTexto(nome, "nome da área");
        Validador.validarTexto(codigo, "código da área");

        this.nome = nome;
        this.codigo = codigo;
        this.cursos = new ArrayList<>();
    }

    public void adicionarCurso(Curso c) {
        this.cursos.add(c);
        c.setArea(this);
    }

    public String gerarLinha() {
        return "AREA;" + this.codigo + ";" + this.nome;
    }

    public String toString() {
        return this.nome + " (" + this.codigo + ")";
    }

    public List<Curso> getCursos() {
        return this.cursos;
    }

    public String getNome() {
        return this.nome;
    }

    public String getCodigo() {
        return this.codigo;
    }
}
