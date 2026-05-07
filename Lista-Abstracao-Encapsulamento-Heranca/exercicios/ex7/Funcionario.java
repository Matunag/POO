public class Funcionario {

    protected String nome;
    protected String cpf;
    protected double salario;

    public Funcionario(String nome, String cpf, double salario) {
        this.nome = nome;
        this.cpf = cpf;
        this.salario = salario;
    }

    public double bonificacao() {
        return salario * 0.10;
    }

    public void aumentarSalario(double percentual) {
        salario += salario * (percentual / 100);
    }

    public double totalProventosAnual() {
        return (salario + bonificacao()) * 12;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public String toString() {
        return "Funcionário: " + nome +
               " | CPF: " + cpf +
               " | Salário: R$ " + String.format("%.2f", salario) +
               " | Bonificação: R$ " + String.format("%.2f", bonificacao()) +
               " | Proventos anuais: R$ " + String.format("%.2f", totalProventosAnual());
    }
}
