package exLivro;


public class PrincipalLivro {
    public static void main(String[] args) {
        Livro livro1 = new Livro();

        livro1.setAutor("James Clear");
        livro1.setTitulo("Hábitos Atômicos");
        livro1.setPaginas(320);

        livro1.exibirDetalhes();

    }
}
