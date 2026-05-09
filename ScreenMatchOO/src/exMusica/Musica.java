package exMusica;
public class Musica {
    String titulo;
    String artista;
    int anoDeLancamento;
    double somaDasAvaliacoes;
    int numAvaliacao;

    void exibirFicha(){
        System.out.println(artista);
        System.out.println(titulo);
        System.out.println(anoDeLancamento);
    }

    // avalias a musica| obter as notas para somar e contar
    void avalia(double nota){
        somaDasAvaliacoes+= nota;
        numAvaliacao++;
        System.out.println(somaDasAvaliacoes);
    }
    double pegaMedia(){
        return somaDasAvaliacoes/numAvaliacao;
    }

    
}
