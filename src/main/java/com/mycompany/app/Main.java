import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Autor autor = new Autor("Lucy Maud Montgomery", "Canadense");
        Livro livro = new Livro("Anne com E", autor, "Romance / Drama");
        Usuario usuario = new Usuario("William Barbosa", 25);

        // Mostrar que o livro está indisponível
        livro.setDisponivel(false);


        Date agora = new Date();

        Emprestimo emprestimo = new Emprestimo(
                agora,
                agora,
                livro,
                usuario
        );

        // Impressão final
        System.out.println("\nLivro: " + livro.getTitulo());
        System.out.println("Autor: " + autor.getNome());
        System.out.println("Genero: " + livro.getGenero());
        System.out.println("\nUsuario: " + usuario.getNome());
        System.out.println("Idade: " + usuario.getIdade());
        System.out.println("\nData de Retirada: " + emprestimo.getDataRetirada());
        System.out.println("Data de Devolucao: " + emprestimo.getDataDevolucao());
    }
}
