package alura.screenmatch.models;

public class Titulo {
    public String nome;
    private int anoDeLancamento;
    private boolean incluidoNoPlano;
    private double somaDasAvaliacoes;
    private int totalDeAvaliacoes;
    private int duracaoEmMinutos;

    public int getTotalDeAvaliacoes(){
        return totalDeAvaliacoes;
    }

    
    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }


    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }

    

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }


    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }


    // metodo sem retorno é void
    // primeiro comprotamento criado da classe 
    public void exibeFichaTecnica(){
        System.out.println(nome); //acessar o atributo do obj
        System.out.println("A duração é de "+ duracaoEmMinutos);
        System.out.println("O ano de lançamneto é " + anoDeLancamento);
    }

    // segundo método(comportamento)

    public void avalia(double nota){
        somaDasAvaliacoes += nota;
        totalDeAvaliacoes++;
    }

    // terceiro método. Esse para obter a media das avaliações
    public double pegaMedia(){
        return somaDasAvaliacoes/totalDeAvaliacoes;
    }
    
}
