public class Usuario extends Pessoa {
    private int idade;
    private Emprestimo[] historico;

    public Usuario(String nome, int idade) {
        super(nome);
        this.idade = idade;
        this.historico = new Emprestimo[50];
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Emprestimo[] getHistorico() {
        return historico;
    }

    public void adicionarEmprestimo(Emprestimo emprestimo) {
        for (int i = 0; i < historico.length; i++) {
            if (historico[i] == null) {
                historico[i] = emprestimo;
                break;
            }
        }
    }
}
