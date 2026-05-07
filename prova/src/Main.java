import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Usuario> usuarios = new ArrayList<>();

        System.out.print("Quantos usuários deseja cadastrar? ");
        int totalUsuarios = Integer.parseInt(sc.nextLine().trim());

        for (int i = 1; i <= totalUsuarios; i++) {
            System.out.println("Usuário " + i);

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Senha: ");
            String senha = sc.nextLine();

            List<Evento> eventosUsuario = new ArrayList<>();

            System.out.print("Quantos eventos este usuário participou? ");
            int totalEventos = Integer.parseInt(sc.nextLine().trim());

            for (int j = 1; j <= totalEventos; j++) {
                System.out.println("\n  Evento " + j + " do usuário " + nome);

                System.out.print("  Descrição: ");
                String descricao = sc.nextLine();

                System.out.print("  Data de início: ");
                String dataInicio = sc.nextLine();

                System.out.print("  Data de fim: ");
                String dataFim = sc.nextLine();

                Evento evento = new Evento(descricao, dataInicio, dataFim, new ArrayList<>());

                System.out.print("  Quantas palestras participou neste evento? ");
                int totalPalestras = Integer.parseInt(sc.nextLine().trim());

                for (int k = 1; k <= totalPalestras; k++) {
                    System.out.println("\n    Palestra " + k);

                    System.out.print("    Nome: ");
                    String nomePalestra = sc.nextLine();

                    System.out.print("    Data: ");
                    String data = sc.nextLine();

                    System.out.print("    Hora de início: ");
                    String horaInicio = sc.nextLine();

                    System.out.print("    Hora de fim: ");
                    String horaFim = sc.nextLine();

                    System.out.print("    Comentário: ");
                    String comentario = sc.nextLine();

                    evento.addPalestra(new Palestra(nomePalestra, data, horaInicio, horaFim, comentario));
                }

                eventosUsuario.add(evento);
            }

            usuarios.add(new Usuario(nome, email, senha, eventosUsuario));
        }

        System.out.println("\n Usuários cadastrados: ");
        for (Usuario u : usuarios) {
            System.out.println(u);
        }

        sc.close();
    }
}