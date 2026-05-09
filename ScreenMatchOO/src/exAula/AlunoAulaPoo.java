package exAula;


public class AlunoAulaPoo {
    private String nome;
    private String turma;
    private String matricula;
    private double frequencia;
    private int anoNascimento;
    private int totalFaltas;
    private double [] notas = new double[3];
    
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getFrequencia() {
        return frequencia;
    }

    public void setFrequencia(double frequencia) {
        this.frequencia = frequencia;
    }

    public int getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(int anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public int getTotalFaltas() {
        return totalFaltas;
    }

    public void setTotalFaltas(int totalFaltas) {
        this.totalFaltas = totalFaltas;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    public double fazerMedia(){
        double soma = 0;
        for(double nota : notas){
            soma += nota;
        }
        return soma / notas.length;
    }
    
    public void exibirInfo(){
        System.out.println(nome);
        System.out.println(turma);
        System.out.println(matricula);
        System.out.println(anoNascimento);
        
    }

    public int calcularIdade(int anoAtual){
            return anoAtual - anoNascimento;
    }

    //registrar faltas

    public void registrarFaltas(){
        totalFaltas++;
    }

    //e verificarSituacao(), que retorna uma String "Aprovado" se a média for maior ou igual a 6.0 e as faltas forem menores que 10, caso contrário, retorna "Reprovado".
    public String verificarSituacao(){
        if(fazerMedia() >= 6.0 && totalFaltas < 10){
            return "Aprovado";
        }
        return "Reprovado";
    }
}
