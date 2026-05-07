public class Televisao {

    private int volume;
    private int canal;

    public Televisao() {
        this.volume = 0;
        this.canal = 0;
    }

    public void aumentarVolume() {
        volume++;
        System.out.println("Volume aumentado.");
    }

    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
            System.out.println("Volume diminuído.");
        } else {
            System.out.println("Volume já está no mínimo.");
        }
    }

    public void trocarCanal(int novoCanal) {
        this.canal = novoCanal;
        System.out.println("Canal trocado.");
    }

    public int getVolume() { return volume; }
    public int getCanal() { return canal; }

    public String toString() {
        return "TV - Canal : " + canal + " | Volume : " + volume;
    }
}
