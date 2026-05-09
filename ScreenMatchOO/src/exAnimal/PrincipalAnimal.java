package exAnimal;

public class PrincipalAnimal {
    public static void main(String[] args) {
        Gato gato = new Gato();
        gato.emitirSom();
        gato.cacarRato();
        gato.arranharMoveis();
        Cachorro dog = new Cachorro();
        dog.emitirSom();
        dog.morderCarteiro();
    }
}
