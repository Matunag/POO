public class ContaSalario extends ContaCorrente {

    public ContaSalario(int numero, Cliente dono) {
        super(numero, dono);
        this.taxa = 0.01;
    }

    @Override
    public void sacar(double valor) {
        saldo = saldo - valor - taxa;

    }

    @Override
    public void depositar(double valor) {
        saldo = saldo + valor - taxa;
    }

    @Override
    public void transferir(double valor, Conta destino) {
        this.sacar(valor);
        destino.depositar(valor);
    }

    public String toString() {
        java.text.DecimalFormat df = new java.text.DecimalFormat("#0.00");
        return "[Conta Salário] Número: " + numero
                + " | Cliente: " + dono.getNome()
                + " - " + dono.getTelefone()
                + " | Saldo: R$ " + df.format(saldo);
    }
}