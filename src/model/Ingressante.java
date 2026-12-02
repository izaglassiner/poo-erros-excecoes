package model;

public class Ingressante extends Aluno {
    private int semIngresso;

    public Ingressante(String nome, String matricula, int semIngresso) throws IllegalArgumentException {
        super(nome, matricula);
        if (semIngresso <= 0) {
            throw new IllegalArgumentException("semestre de ingresso inválido. Digite um valor maior que zero.");
        }
        this.semIngresso = semIngresso;
    }

    public String getTipo() {
        return "INGRESSANTE";
    }

    public String toString(){
        return super.toString() + " - " + this.getTipo();
    }

    public String gerarLinha() {
        return this.getTipo() + ";" +
                this.getMatricula() + ";" +
                this.getNome() + ";" +
                this.getQuestionarioRespondido() + ";" +
                this.semIngresso + ";" +
                this.getCurso().getCodigo();
    }

    public int getSemIngresso(){
        return this.semIngresso;
    }
}
