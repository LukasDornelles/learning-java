package exPessoa;
public class PrincipalPessoa {
    public static void main(String[] args) {
        Pessoa saudacao = new Pessoa();
        saudacao.boasVindas();

        Pessoa info = new Pessoa();
        info.nome = "Maria";
        info.cpf = 00012300012;
        info.endereco = "Do Bairro";
        info.exibeInfo();
    }
}
