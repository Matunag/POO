import java.util.Scanner;

public class CadastroMorador {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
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

            System.out.println("\nMorador cadastrado:");
            System.out.println(morador);

            System.out.print("\nDeseja cadastrar mais um morador? (s/n): ");
            continuar = sc.nextLine();

        } while (continuar.equalsIgnoreCase("s"));

        sc.close();
    }
}
