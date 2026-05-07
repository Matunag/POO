import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalLivro {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Livro> livraria = new ArrayList<>();

        int codigo;

        do {
            System.out.print("\nCódigo do livro (0 para encerrar): ");
            codigo = sc.nextInt();
            sc.nextLine();

            if (codigo != 0) {
                System.out.print("Título: ");
                String titulo = sc.nextLine();

                Livro livro = new Livro(codigo, titulo);

                System.out.print("Gênero: ");
                livro.setGenero(sc.nextLine());

                System.out.print("Editora: ");
                livro.setEditora(sc.nextLine());

                System.out.print("Edição (ex: 8a. edição): ");
                livro.setEdicao(sc.nextLine());

                System.out.print("Ano: ");
                livro.setAno(sc.nextInt());
                sc.nextLine();

                System.out.print("Local (cidade): ");
                livro.setLocal(sc.nextLine());

                System.out.print("Nome do autor: ");
                String nomeAutor = sc.nextLine();

                System.out.print("Sobrenome do autor: ");
                String sobrenomeAutor = sc.nextLine();

                System.out.print("Nome intermediário do autor: ");
                String intermediarioAutor = sc.nextLine();

                livro.setAutor(new Pessoa(nomeAutor, sobrenomeAutor, intermediarioAutor));

                livraria.add(livro);
            }

        } while (codigo != 0);

        System.out.println("\n=== CATÁLOGO DA LIVRARIA ===\n");
        for (Livro l : livraria) {
            System.out.println(l);
            System.out.println();
        }

        System.out.println("Total de livros cadastrados: " + Livro.getTotalLivros());
        Livro.mostrarTotaisPorGenero();

        sc.close();
    }
}
