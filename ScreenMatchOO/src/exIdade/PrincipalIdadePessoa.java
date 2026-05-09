package exIdade;
public class PrincipalIdadePessoa {
    public static void main(String[] args) {
        IdadePessoa pessoa1 = new IdadePessoa();

        pessoa1.setNome("Lucas");
        pessoa1.setIdade(10);

        pessoa1.verificaIdade();

        IdadePessoa pessoa2 = new IdadePessoa();

        pessoa2.setNome("Maria");
        pessoa2.setIdade(21);
        pessoa2.verificaIdade();
        
    }
}
