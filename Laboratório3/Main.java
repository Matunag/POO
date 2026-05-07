import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Para didática o primeiro produto terá apenas o id que será produzido automaticamente\n");

        Produto p1 = new Produto();

        System.out.print("Digite as informações do segundo produto: ");
        System.out.print("Nome: ");
        String nome = sc.next();
        Produto p2 = new Produto(nome);

        System.out.print("Digite as informações do terceiro produto: ");
        System.out.print("Nome: ");
        nome = sc.next();
        System.out.print("Quantidade: ");
        int qtd = sc.nextInt();
        Produto p3 = new Produto(nome, qtd);

        System.out.print("Digite as informações do quarto produto: ");
        System.out.print("Nome: ");
        nome = sc.next();
        System.out.print("Quantidade: ");
        qtd = sc.nextInt();
        System.out.print("Tipo: ");
        String tipo = sc.next();
        System.out.print("Valor: ");
        float valor = sc.nextFloat();
        Produto p4 = new Produto(nome, qtd, tipo, valor);

        
        System.out.println("Operações com o produto 1\n" + p1);

        System.out.print("Quantidade para vender: ");
        p1.vender(sc.nextInt());

        System.out.print("Quantidade para comprar com novo valor: ");
        qtd = sc.nextInt();
        System.out.print("Novo valor: ");
        p1.comprar(qtd, sc.nextFloat());

        System.out.print("Quantidade para comprar sem alterar valor: ");
        p1.comprar(sc.nextInt());

        System.out.println("Estado final do produto 1\n" + p1);

        System.out.println("Operações com o produto 2\n" + p2);

        System.out.print("Quantidade para vender: ");
        p2.vender(sc.nextInt());

        System.out.print("Quantidade para comprar com novo valor: ");
        qtd = sc.nextInt();
        System.out.print("Novo valor: ");
        p2.comprar(qtd, sc.nextFloat());

        System.out.print("Quantidade para comprar sem alterar valor: ");
        p2.comprar(sc.nextInt());

        System.out.println("Estado final do produto 2\n" + p2);

        System.out.println("Operações com o produto 3\n" + p3);

        System.out.print("Quantidade para vender: ");
        p3.vender(sc.nextInt());

        System.out.print("Quantidade para comprar com novo valor: ");
        qtd = sc.nextInt();
        System.out.print("Novo valor: ");
        p3.comprar(qtd, sc.nextFloat());

        System.out.print("Quantidade para comprar sem alterar valor: ");
        p3.comprar(sc.nextInt());

        System.out.println("Estado final do produto 3\n" + p3);

        System.out.println("Operações com o produto 4\n" + p4);

        System.out.print("Quantidade para vender: ");
        p4.vender(sc.nextInt());

        System.out.print("Quantidade para comprar com novo valor: ");
        qtd = sc.nextInt();
        System.out.print("Novo valor: ");
        p4.comprar(qtd, sc.nextFloat());

        System.out.print("Quantidade para comprar sem alterar valor: ");
        p4.comprar(sc.nextInt());

        System.out.println("Estado final do produto 4\n" + p4);

        System.out.println("Checagem de igualdade de produtos\n");

        System.out.println("P1 e P2: " + (p1.igual(p2) ? "iguais" : "diferentes"));
        System.out.println("P1 e P3: " + (p1.igual(p3) ? "iguais" : "diferentes"));
        System.out.println("P1 e P4: " + (p1.igual(p4) ? "iguais" : "diferentes"));
        System.out.println("P2 e P3: " + (p2.igual(p3) ? "iguais" : "diferentes"));
        System.out.println("P2 e P4: " + (p2.igual(p4) ? "iguais" : "diferentes"));
        System.out.println("P3 e P4: " + (p3.igual(p4) ? "iguais" : "diferentes"));

        sc.close();
    }
}