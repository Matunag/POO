import java.text.DecimalFormat;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(int numero, Cliente dono) {
        super(numero, dono);
    }

    public void atualizaSaldo(double percentual) {
        double rendimento = saldo * (percentual / 100.0);
        saldo = saldo + rendimento;
    }

    @Override
    public void transferir(double valor, Conta destino) {
        this.sacar(valor);
        destino.depositar(valor);
    }

    public String toString() {
        return "[Conta Poupança] " + super.toString();
    }
}