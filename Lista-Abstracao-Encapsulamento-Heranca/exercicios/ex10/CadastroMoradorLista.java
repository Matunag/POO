import java.util.ArrayList;
import java.util.Scanner;

public class CadastroMoradorLista {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Morador> moradores = new ArrayList<>();
        String continuar;

        do {
            System.out.println("\n=== Cadastro de Morador ===");

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("CPF: ");
            String cpf = sc.nextLine();

            System.out.print("Celular: ");
            String celular = sc.nextLine();

            System.out.print("Data de Nascimento (dd/mm/aaaa): ");
            String dataNascimento = sc.nextLine();

            System.out.print("Sexo (M/F): ");
            String sexo = sc.nextLine();

            System.out.print("Bloco: ");
            String bloco = sc.nextLine();

            System.out.print("Apartamento: ");
            int apartamento = sc.nextInt();
            sc.nextLine();

            System.out.print("Código de Acesso: ");
            String codigoAcesso = sc.nextLine();

            Morador morador = new Morador(nome, cpf, celular, dataNascimento,
                                          sexo, bloco, apartamento, codigoAcesso);
            moradores.add(morador);
            System.out.println("Morador adicionado à lista.");

            System.out.print("\nDeseja cadastrar mais um morador? (s/n): ");
            continuar = sc.nextLine();

        } while (continuar.equalsIgnoreCase("s"));

        System.out.println("\n=== LISTA DE MORADORES CADASTRADOS ===\n");
        for (Morador m : moradores) {
            System.out.println(m);
            System.out.println();
        }

        System.out.println("Total de moradores cadastrados: " + Morador.getSequencia());

        sc.close();
    }
}
