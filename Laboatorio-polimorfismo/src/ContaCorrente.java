public class ContaCorrente extends Conta {

    protected double taxa = 0.05;

    public ContaCorrente(int numero, Cliente dono) {
        super(numero, dono);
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
        return "[Conta Corrente] " + super.toString();
    }
}