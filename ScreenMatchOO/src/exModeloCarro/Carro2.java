package exModeloCarro;
public class Carro2 {
    private String modelo;
    private double precoano1;
    private double precoano2;
    private double precoano3;
    
    public void definirModelo(String modelo){
        this.modelo = modelo;
    }

    public void definirPreco(double precoano1, double precoano2, double precoano3){
        this.precoano1 = precoano1;
        this.precoano2 = precoano2;
        this.precoano3 = precoano3;
    }

    public void exibirInformacoes(){
       
        System.out.println("Modelo do carro: " + modelo);
        System.out.println("Preco do primeiro ano: " + precoano1);
        System.out.println("Preco do segundo ano: " + precoano2);
        System.out.println("Preco do terceiro ano: " + precoano3);
        System.out.println("Menor preço " + calcularMenorPreco());
        System.out.println("Maior preço " + calcularMaiorPreco());
    }

    private double calcularMenorPreco(){
        double menorPreco = precoano1;

        if(precoano2 < menorPreco){
            menorPreco = precoano2;
        }
        if(precoano3 < menorPreco){
            menorPreco = precoano3;
        }
        return menorPreco;
    }

    private double calcularMaiorPreco(){
        double maiorPreco = precoano1;

        if(precoano2 > maiorPreco){
            maiorPreco = precoano2;
        }
        if(precoano3 > maiorPreco){
            maiorPreco = precoano3;
        }
        return maiorPreco;
    }

}
