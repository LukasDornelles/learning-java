package exContaBancaria1;


public class PrincialContaBancaria {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();

        conta1.titular = "Lucas";
        conta1.setNumeroConta(12345);
        conta1.setSaldo(75000);

        System.out.println("Titilar: " + conta1.titular);
        System.out.println("Número da conta: " + conta1.getNumeroConta());
        System.out.println("Saldo: " + conta1.getSaldo());

    }
}
