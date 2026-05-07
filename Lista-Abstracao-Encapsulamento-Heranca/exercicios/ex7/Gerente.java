public class Gerente extends Funcionario {

    private int senha;

    public Gerente(String nome, String cpf, double salario, int senha) {
        super(nome, cpf, salario);
        this.senha = senha;
    }

    @Override
    public double bonificacao() {
        return salario * 0.15;
    }

    public int getSenha() { return senha; }
    public void setSenha(int senha) { this.senha = senha; }

    @Override
    public String toString() {
        return "Gerente: " + nome +
               " | CPF: " + cpf +
               " | Salário: R$ " + String.format("%.2f", salario) +
               " | Bonificação: R$ " + String.format("%.2f", bonificacao()) +
               " | Proventos anuais: R$ " + String.format("%.2f", totalProventosAnual());
    }
}
