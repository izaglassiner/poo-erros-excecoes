package model;

public class Ingressante extends Aluno {
    private int semIngresso;

    public Ingressante(String nome, String matricula, int semIngresso){
        super(nome, matricula);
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
