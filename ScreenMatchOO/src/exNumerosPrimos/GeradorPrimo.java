package exNumerosPrimos;

public class GeradorPrimo extends NumeroPrimos{

    public int gerarProximoPrimo(int ultimoPrimoConhecido){
        int proximoNumero = ultimoPrimoConhecido +1;
        while(!verificarPrimo(proximoNumero)){
            proximoNumero++;
        }
        return proximoNumero;
    }
}
