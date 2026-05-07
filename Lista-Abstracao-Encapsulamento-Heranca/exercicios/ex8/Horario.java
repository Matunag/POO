public class Horario {

    private int hora;
    private int minuto;
    private int segundo;

    public Horario(int hora) {
        this.hora = hora;
        this.minuto = 0;
        this.segundo = 0;
    }

    public Horario(int hora, int minuto, int segundo) {
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
    }

    public boolean validarHora(int hora) {
        return hora >= 0 && hora <= 23;
    }

    public boolean validarMinuto(int minuto) {
        return minuto >= 0 && minuto <= 59;
    }

    public boolean validarSegundo(int segundo) {
        return segundo >= 0 && segundo <= 59;
    }

    public void setHora(int hora) {
        if (validarHora(hora)) this.hora = hora;
        else System.out.println("Hora inválida: " + hora);
    }

    public void setMinuto(int minuto) {
        if (validarMinuto(minuto)) this.minuto = minuto;
        else System.out.println("Minuto inválido: " + minuto);
    }

    public void setSegundo(int segundo) {
        if (validarSegundo(segundo)) this.segundo = segundo;
        else System.out.println("Segundo inválido: " + segundo);
    }

    public void setHorario(int hora, int minuto, int segundo) {
        setHora(hora);
        setMinuto(minuto);
        setSegundo(segundo);
    }

    public int getHora() { return hora; }
    public int getMinuto() { return minuto; }
    public int getSegundo() { return segundo; }

    public String getHorarioCompleto() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }

    public static int diferencaEmMinutos(Horario h1, Horario h2) {
        int totalMin1 = h1.hora * 60 + h1.minuto + h1.segundo / 60;
        int totalMin2 = h2.hora * 60 + h2.minuto + h2.segundo / 60;
        return Math.abs(totalMin1 - totalMin2);
    }

    @Override
    public String toString() {
        return getHorarioCompleto();
    }
}
