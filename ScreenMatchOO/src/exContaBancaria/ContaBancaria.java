package exContaBancaria;

public class ContaBancaria {
    protected double saldo;


    public void depositar(double valor){
        saldo += valor;
        System.out.println("Deposito de " + valor + "realizado");
        System.out.println("Saldo atualizado: " + saldo);

    }

    public void sacar(double valor){
        if(valor <= saldo){
            saldo-= valor;
            System.out.println("Saque de "+ valor + " realizado com sucesso");
        }else{
            System.out.println("Operação indisponivel!");
        }
    }

    public void consultarSaldo(){
        System.out.println("Saldo em conta: " + saldo);
    }
}
