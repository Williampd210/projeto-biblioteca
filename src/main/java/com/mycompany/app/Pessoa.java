public class Pessoa {
    private String nome;
    private Livro[] livros; // livros relacionados (não obrigatório usar)

    public Pessoa(String nome) {
        this.nome = nome;
        this.livros = new Livro[10]; // exemplo
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Livro[] getLivros() {
        return livros;
    }

    public void adicionarLivro(Livro livro) {
        for (int i = 0; i < livros.length; i++) {
            if (livros[i] == null) {
                livros[i] = livro;
                break;
            }
        }
    }
}
