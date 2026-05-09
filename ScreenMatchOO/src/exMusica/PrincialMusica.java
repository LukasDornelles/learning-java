package exMusica;
public class PrincialMusica {
    public static void main(String[] args) {
        Musica ficha = new Musica();
        ficha.artista = "Michael Jackson";
        ficha.titulo = "Whos bad?";
        ficha.anoDeLancamento = 1980;
        ficha.exibirFicha();

        ficha.avalia(10);
        ficha.avalia(7);
        double media = ficha.pegaMedia();
        System.out.println(media);

    }

}
