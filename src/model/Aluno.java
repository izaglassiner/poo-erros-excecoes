package model;

public abstract class Aluno implements Comparable<Aluno>, Salvavel {
    private String nome;
    private String matricula;
    private boolean questionarioRespondido;
    private Curso curso;

    public Aluno(String nome, String matricula) throws IllegalArgumentException {
        Validador.validarTexto(nome, "nome");
        Validador.validarTexto(matricula, "matrícula");

        this.nome = nome;
        this.matricula = matricula;
        this.questionarioRespondido = false;
    }

    public abstract String getTipo();

    public boolean regular(){
        return this.questionarioRespondido;
    }

    public void cadastrarResposta() throws IllegalArgumentException {
        if (this.questionarioRespondido) {
            throw new IllegalArgumentException("o aluno " + this.matricula + " já respondeu ao questionário.");
        }
        this.questionarioRespondido = true;
    }

    public int compareTo(Aluno a) {
        int resultado = this.nome.compareTo(a.getNome());

        if (resultado == 0) {
            resultado = this.matricula.compareTo(a.getMatricula());
        }
        return resultado;
    }

    public String toString(){
        return this.nome + " (" + this.matricula + ")";
    }

    public String getNome(){
        return this.nome;
    }

    public String getMatricula(){
        return this.matricula;
    }

    public boolean getQuestionarioRespondido(){
        return this.questionarioRespondido;
    }

    public Curso getCurso() {
        return this.curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
}
