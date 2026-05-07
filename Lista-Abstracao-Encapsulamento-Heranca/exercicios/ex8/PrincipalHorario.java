import java.util.Scanner;

public class PrincipalHorario {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Horario[] horarios = new Horario[2];

        for (int i = 0; i < 2; i++) {
            System.out.println("=== Horário " + (i + 1) + " ===");

            int hora, minuto, segundo;

            do {
                System.out.print("Hora (0-23): ");
                hora = sc.nextInt();
            } while (!new Horario(0).validarHora(hora));

            do {
                System.out.print("Minuto (0-59): ");
                minuto = sc.nextInt();
            } while (!new Horario(0).validarMinuto(minuto));

            do {
                System.out.print("Segundo (0-59): ");
                segundo = sc.nextInt();
            } while (!new Horario(0).validarSegundo(segundo));

            horarios[i] = new Horario(hora, minuto, segundo);
        }

        System.out.println("\nHorário 1: " + horarios[0]);
        System.out.println("Horário 2: " + horarios[1]);
        System.out.println("Diferença: " + Horario.diferencaEmMinutos(horarios[0], horarios[1]) + " minutos");

        sc.close();
    }
}
