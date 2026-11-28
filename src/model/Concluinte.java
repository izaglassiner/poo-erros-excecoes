package model;

public class Concluinte extends Aluno {
    private double notaFormacaoGeral;
    private double notaComponentEspecifico;
    private boolean presente;

    public Concluinte(String nome, String matricula){
        super(nome, matricula);
        this.notaFormacaoGeral = 0.00;
        this.notaComponentEspecifico = 0.00;
        this.presente = false;
    }

    public void cadastrarProva(double n1, double n2) throws IllegalArgumentException {
        if (this.presente) {
            throw new IllegalArgumentException("o aluno " + this.getMatricula() + " já tem resultado de prova cadastrado.");
        }
        if (!(n1 >= 0 && n1 <= 10)) {
            throw new IllegalArgumentException("nota de formação geral inválida. A nota deve estar entre 0 e 10.");
        }
        if (!(n2 >= 0 && n2 <= 10)) {
            throw new IllegalArgumentException("nota de conhecimentos específicos inválida. A nota deve estar entre 0 e 10.");
        }

        this.presente = true;
        this.notaFormacaoGeral = n1;
        this.notaComponentEspecifico = n2;
    }

    public double calcularNota(){
        double nota = ((3 * this.notaFormacaoGeral) + (7 * this.notaComponentEspecifico)) / 10;
        return nota;
    }

    public boolean regular(){
        return this.presente && super.regular();
    }

    public String getTipo() {
        return "CONCLUINTE";
    }

    public String toString(){
        return super.toString() + " - " + this.getTipo();
    }

    public String gerarLinha() {
        return this.getTipo() + ";" +
                this.getMatricula() + ";" +
                this.getNome() + ";" +
                this.getQuestionarioRespondido() + ";" +
                this.presente + ";" +
                this.notaFormacaoGeral + ";" +
                this.notaComponentEspecifico + ";" +
                this.getCurso().getCodigo();
    }

    public boolean getPresente(){
        return this.presente;
    }
}
