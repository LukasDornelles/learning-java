package exNumerosPrimos;

public class NumeroPrimos {

    public boolean verificarPrimo(int numero){
        if(numero <= 1){
            return false;
        }
        for( int i = 2; i * i <= numero; i++){
            if(numero % i ==0){
                return false;
            }
        }
        return true;
    }

    public void listarPrimos( int limiteSuperior){
        System.out.println("Número primos até " + limiteSuperior + ": ");
        for(int i = 2; i <=limiteSuperior; i++){
            if(verificarPrimo(i)){
                System.out.println(i + " ");
            }
        }
        System.out.println();
    }
    
}
