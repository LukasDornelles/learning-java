package exContaBancaria;

public class ContaCorrente extends ContaBancaria{
    private double tarifa;

    public void cobrarTarifa(){
        saldo =- tarifa;
        System.out.println("Tarifa mensal: " + tarifa);
    }
}
