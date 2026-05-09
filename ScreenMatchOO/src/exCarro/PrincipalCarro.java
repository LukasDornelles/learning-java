package exCarro;
public class PrincipalCarro {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.modelo = "Tracker";
        carro1.ano = 2018;
        carro1.cor = "Azul";
        carro1.exibirFichaCarro();
        int anoDoCarro = carro1.idadeCarro(2026);
        System.out.println(anoDoCarro);
    }
}
