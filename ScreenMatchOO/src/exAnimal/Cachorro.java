package exAnimal;

public class Cachorro extends Animal {
    @Override
    public void emitirSom(){
        System.out.println("AU! AU!");
    }

    public void morderCarteiro(){
        System.out.println("carteiro - aiaiaiaiai");
    }
}
