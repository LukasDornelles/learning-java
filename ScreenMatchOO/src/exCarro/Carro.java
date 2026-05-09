package exCarro;
public class Carro {
    String modelo;
    int ano;
    String cor;

    void exibirFichaCarro(){
        System.out.println(modelo);
        System.out.println(ano);
        System.out.println(cor);
    }

    int idadeCarro(int data){
        
        return data - ano;
    
    }
}
