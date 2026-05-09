package exAnimal;
import exNumerosPrimos.exAnimal.Animal;

public class Gato extends Animal{

    @Override
    public void emitirSom() {
        System.out.println("miau!");
    }

    public void cacarRato(){
        System.out.println("Gato caça rato");
    }
    
    public void arranharMoveis(){
        System.out.println("grrrrrr");
    }
}
