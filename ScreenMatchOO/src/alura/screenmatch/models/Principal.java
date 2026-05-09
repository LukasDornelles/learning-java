package alura.screenmatch.models;
import alura.screenmatch.calculo.CalculadoraDeTempo;


public class Principal {
    public static void main(String[] args) {
        Filme meuFilme = new Filme(); // criamos um tipo(o modelo) antes 
    //  classe/ variavel / novo obj do tipo filme
        meuFilme.setNome("Poderoso chefão");
        meuFilme.setAnoDeLancamento(1980);
        meuFilme.setDuracaoEmMinutos(240);

        
        // meuFilme.exibeFichaTecnica();
        // meuFilme.avalia(8);
        // meuFilme.avalia(5);
        // meuFilme.avalia(10);

        // System.out.println("total de avaliações " + meuFilme.getTotalDeAvaliacoes());
        // System.out.println(meuFilme.pegaMedia());
        
        Serie himym = new Serie();
        himym.setNome("How I met your mother");
        himym.setAnoDeLancamento(2005);
        himym.setEpisodiosPorTemp(25);
        himym.setTemporadas(9);
        himym.setMinutosPorEpisodio(20);
        himym.exibeFichaTecnica();
        System.out.println("Minutos totais da serie: " + himym.getDuracaoEmMinutos() + " min ");



        Filme meuFilme2= new Filme(); 
        meuFilme2.setNome("Bad Boys");
        meuFilme2.setAnoDeLancamento(1995);
        meuFilme2.setDuracaoEmMinutos(115);

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();

        calculadora.inclui(meuFilme);
        calculadora.inclui(meuFilme2);
        calculadora.inclui(himym);

        System.out.println("O tempo total d de maratona: " + calculadora.getTempoTotal());

        meuFilme2.exibeFichaTecnica();
    }

    
}
