import java.util.ArrayList;

public class Empresa {

    private String cnpj;
    private String nome;
    private ArrayList<Funcionario> funcionarios;

    public Empresa(String cnpj, String nome) {
        this.cnpj = cnpj;
        this.nome = nome;
        this.funcionarios = new ArrayList<>();
    }

    public void adicionarFuncionario(Funcionario f) {
        funcionarios.add(f);
    }

    public void mostrarFuncionarios() {
        System.out.println("=== Funcionários de " + nome + " ===");
        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }
    }

    public void aplicarAumento(double percentual) {
        for (Funcionario f : funcionarios) {
            f.aumentarSalario(percentual);
        }
        System.out.println("Aumento de " + percentual + "% aplicado a todos os funcionários.");
    }

    public String getCnpj() { return cnpj; }
    public String getNome() { return nome; }
    public ArrayList<Funcionario> getFuncionarios() { return funcionarios; }
}
