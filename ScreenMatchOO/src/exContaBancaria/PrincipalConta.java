package exContaBancaria;

public class PrincipalConta {
    public static void main(String[] args) {
       ContaBancaria conta1 = new ContaBancaria();
        conta1.depositar(1000);
        conta1.consultarSaldo();
        conta1.sacar(20);
        conta1.consultarSaldo();
   } 
}
    
