package exNumerosPrimos;

public class Vericar extends NumeroPrimos {
    public void verificarSeePrimo(int numero){
        if(verificarPrimo(numero)){
            System.out.println( numero + "é primo");
        }else{
            System.out.println(numero + " não é primo");
        }
    }
}
