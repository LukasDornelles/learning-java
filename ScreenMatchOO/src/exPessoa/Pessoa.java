package exPessoa;
public class Pessoa {
    String nome;
    int cpf;
    int number;
    String endereco;

    void boasVindas(){
        System.out.println("Olá mundo!");
    }

    void exibeInfo(){
        System.out.println(nome);
        System.out.println(cpf);
        System.out.println(endereco);
    }

}
