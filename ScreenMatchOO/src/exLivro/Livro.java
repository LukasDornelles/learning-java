package exLivro;
public class Livro {
    private String titulo;
    private String autor;
    private int paginas;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public void exibirDetalhes(){
        System.out.println("Titulo da obra: " + titulo);
        System.out.println("Nome do autor: " + autor);
        System.out.println("Numero de paginas: " + paginas );
    }
}
