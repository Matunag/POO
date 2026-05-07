import Contatos

public class Main {
    public static void main(String[] args) {

        Contatos c1 = new Contatos();
        c1.nome      = "Maria Oliveira";
        c1.telefone  = "(62) 99100-1111";
        c1.instagram = "@maria.oli";
        c1.endereco  = "Rua das Flores, 10 - Goiânia";
        c1.email     = "maria@email.com";
        c1.tipo      = "Cliente";

        Contatos c2 = new Contatos();
        c2.nome      = "Distribuidora ABC";
        c2.telefone  = "(11) 3344-5566";
        c2.instagram = "@dist.abc";
        c2.endereco  = "Av. Industrial, 200 - São Paulo";
        c2.email     = "contato@abc.com";
        c2.tipo      = "Fornecedor";

        Contatos c3 = new Contatos();
        c3.nome      = "João Santos";
        c3.telefone  = "(62) 98877-6655";
        c3.instagram = "@joao.s";
        c3.endereco  = "Rua Anhanguera, 55 - Goiânia";
        c3.email     = "joao@email.com";
        c3.tipo      = "Funcionário";

        // println chama o toString() automaticamente
        System.out.println(c1);
        System.out.println("----------");
        System.out.println(c2);
        System.out.println("----------");
        System.out.println(c3);
    }
}
