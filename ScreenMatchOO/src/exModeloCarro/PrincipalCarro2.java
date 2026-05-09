package exModeloCarro;
public class PrincipalCarro2 {
    public static void main(String[] args) {
        ModeloCarro carro1 = new ModeloCarro();
        carro1.setNome("Tracker");
        carro1.definirModelo("SUV");
        carro1.definirPreco(40000, 63000, 50000);
        carro1.setCor("Azul");
        carro1.setCambio("Manual");
        carro1.setDirecao("Hidraulica");


        System.out.println(carro1.getNome());
        carro1.exibirInformacoes();
    }
}
