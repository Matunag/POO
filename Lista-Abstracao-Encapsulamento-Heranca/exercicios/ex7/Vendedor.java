public class Vendedor extends Funcionario {

    private double[] vendasMensais;  // total de vendas nos 12 meses
    private double percentualComissao;

    public Vendedor(String nome, String cpf, double salario, double percentualComissao) {
        super(nome, cpf, salario);
        this.vendasMensais = new double[12];
        this.percentualComissao = percentualComissao;
    }

    public void setVendaMes(int mes, double valor) {
        if (mes >= 0 && mes < 12) {
            vendasMensais[mes] = valor;
        }
    }

    public double getVendaMes(int mes) {
        return vendasMensais[mes];
    }

    public double comissaoMes(int mes) {
        return vendasMensais[mes] * (percentualComissao / 100);
    }

    public double totalComissaoAnual() {
        double total = 0;
        for (int i = 0; i < 12; i++) {
            total += comissaoMes(i);
        }
        return total;
    }

    @Override
    public double totalProventosAnual() {
        return (salario + bonificacao()) * 12 + totalComissaoAnual();
    }

    public double getPercentualComissao() { return percentualComissao; }
    public void setPercentualComissao(double percentualComissao) { this.percentualComissao = percentualComissao; }

    @Override
    public String toString() {
        return "Vendedor: " + nome +
               " | CPF: " + cpf +
               " | Salário: R$ " + String.format("%.2f", salario) +
               " | Comissão anual: R$ " + String.format("%.2f", totalComissaoAnual()) +
               " | Proventos anuais: R$ " + String.format("%.2f", totalProventosAnual());
    }
}
