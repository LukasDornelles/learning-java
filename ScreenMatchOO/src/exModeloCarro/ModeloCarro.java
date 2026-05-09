package exModeloCarro;


public class ModeloCarro extends Carro2{
    private String nome;
    private String cor;
    private String cambio;
    private String direcao;
    private String ar;
    private boolean ipva;

    
    
    
    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public void setCambio(String cambio) {
        this.cambio = cambio;
    }


    public void setDirecao(String direcao) {
        this.direcao = direcao;
    }


    public void setAr(String ar) {
        this.ar = ar;
    }


    public void setIpva(boolean ipva) {
        this.ipva = ipva;
    }


    public String getCor() {
        return cor;
    }


    public void setCor(String cor) {
        this.cor = cor;
    }


       
}
