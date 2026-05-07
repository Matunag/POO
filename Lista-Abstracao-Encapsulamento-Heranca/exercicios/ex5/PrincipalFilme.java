import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalFilme {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Filme> filmes = new ArrayList<>();

        int codigo;

        do {
            System.out.print("Código do filme (0 para encerrar): ");
            codigo = sc.nextInt();
            sc.nextLine();

            if (codigo != 0) {
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                Filme f = new Filme(codigo, nome);

                System.out.print("Gênero: ");
                f.setGenero(sc.nextLine());

                System.out.print("Ano: ");
                f.setAno(sc.nextInt());
                sc.nextLine();

                System.out.print("Autor principal: ");
                f.setAutorPrincipal(sc.nextLine());

                filmes.add(f);
                System.out.println("Filme cadastrado: " + f);
                System.out.println();
            }

        } while (codigo != 0);

        System.out.println("\n=== Total de filmes criados: " + Filme.getTotalFilmes() + " ===");

        sc.close();
    }
}
