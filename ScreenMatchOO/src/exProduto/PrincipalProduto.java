package exProduto;
public class PrincipalProduto {
    public static void main(String[] args) {
        Produto produto = new Produto("Camiseta", 300.00);

        System.out.println("Nome do produto: "+ produto.getNome());
        System.out.println("Preço: " + produto.getPreco());

        produto.aplicarDesconto(20);
        System.out.println("O preço com desconto é: " + produto.getPreco());
        
    }
}
