public class Robo {

    private int numero;
    private String status;
    private double posicaoX;
    private double posicaoY;
    private double quantidadePo;
    private double limitePo;

    public Robo(int numero, double limitePo) {
        this.numero = numero;
        this.status = "desligado";
        this.posicaoX = 0;
        this.posicaoY = 0;
        this.quantidadePo = 0;
        this.limitePo = limitePo;
    }

    public void ligar() {
        status = "ligado";
        System.out.println("Robô " + numero + " ligado.");
    }

    public void desligar() {
        status = "desligado";
        System.out.println("Robô " + numero + " desligado.");
    }

    public void andar(double x, double y) {
        if (status.equals("desligado")) {
            System.out.println("Robô " + numero + " está desligado. Ligue primeiro.");
            return;
        }
        posicaoX += x;
        posicaoY += y;
        status = "andando";
        System.out.println("Robô " + numero + " andou.");
    }

    public void parar() {
        if (status.equals("desligado")) {
            System.out.println("Robô " + numero + " está desligado.");
            return;
        }
        status = "parado";
        System.out.println("Robô " + numero + " parou.");
    }

    public void aspirar(double quantidade) {
        if (status.equals("desligado")) {
            System.out.println("Robô " + numero + " está desligado. Ligue primeiro.");
            return;
        }
        quantidadePo += quantidade;
        if (quantidadePo >= limitePo) {
            quantidadePo = limitePo;
            desligar();
            System.out.println("ATENÇÃO: Robô " + numero + " atingiu o limite de pó e foi desligado!");
        } else {
            System.out.println("Robô " + numero + " aspirou " + quantidade + " de pó.");
        }
    }

    public int getNumero() { return numero; }
    public String getStatus() { return status; }
    public double getPosicaoX() { return posicaoX; }
    public double getPosicaoY() { return posicaoY; }
    public double getQuantidadePo() { return quantidadePo; }
    public double getLimitePo() { return limitePo; }

    public String toString() {
        return "Robô #" + numero +
               " | Status: " + status +
               " | Posição: (" + posicaoX + ", " + posicaoY + ")" +
               " | Pó: " + quantidadePo + "/" + limitePo;
    }
}
