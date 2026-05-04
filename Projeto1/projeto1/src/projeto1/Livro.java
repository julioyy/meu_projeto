package projeto1;
public class Livro {

    private String isbn;
    private String nome;
    private Autor autor;

    // Construtor
    public Livro(String isbn, String nome, Autor autor) {
        this.isbn = isbn;
        this.nome = nome;
        this.autor = autor;
    }

    // Getter e Setter
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}