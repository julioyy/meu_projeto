package projeto1;
public class Principal {

    public static void main(String[] args) {

        Autor autor = new Autor(1, "Machado de Assis");

        Livro livro = new Livro("123456789", "Dom Casmurro", autor);

        System.out.println("Autor:");
        System.out.println("Código: " + autor.getCodigo());
        System.out.println("Nome: " + autor.getNome());

        System.out.println("\nLivro:");
        System.out.println("ISBN: " + livro.getIsbn());
        System.out.println("Nome: " + livro.getNome());
        System.out.println("Autor: " + livro.getAutor().getNome());
    }
}