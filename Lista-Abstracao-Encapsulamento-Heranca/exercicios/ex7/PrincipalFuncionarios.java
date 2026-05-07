import java.util.ArrayList;

public class PrincipalFuncionarios {

    public static void main(String[] args) {

        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        ArrayList<Gerente> gerentes = new ArrayList<>();
        ArrayList<Vendedor> vendedores = new ArrayList<>();

        funcionarios.add(new Funcionario("Ana Lima",     "111.111.111-11", 2500));
        funcionarios.add(new Funcionario("Bruno Costa",  "222.222.222-22", 3000));
        funcionarios.add(new Funcionario("Carla Souza",  "333.333.333-33", 2800));
        funcionarios.add(new Funcionario("Diego Alves",  "444.444.444-44", 3200));
        funcionarios.add(new Funcionario("Eva Martins",  "555.555.555-55", 2700));

        Gerente g1 = new Gerente("Fábio Nunes",  "666.666.666-66", 6000, 1234);
        Gerente g2 = new Gerente("Gisele Rocha", "777.777.777-77", 7000, 5678);
        gerentes.add(g1);
        gerentes.add(g2);

        Vendedor v1 = new Vendedor("Hélio Silva",   "888.888.888-88", 2000, 5);
        Vendedor v2 = new Vendedor("Íris Teixeira", "999.999.999-99", 2200, 7);
        Vendedor v3 = new Vendedor("João Pereira",  "101.010.101-01", 1800, 6);
        Vendedor v4 = new Vendedor("Karen Ramos",   "121.212.121-21", 2100, 5);
        Vendedor v5 = new Vendedor("Lúcio Barros",  "131.313.131-31", 1900, 8);

        double[] vendasV1 = {5000,4500,6000,5500,4800,5200,4900,5100,5300,5700,6200,7000};
        double[] vendasV2 = {3000,3200,3500,2800,3100,3300,3400,3600,3200,3700,4000,4500};
        double[] vendasV3 = {2000,2200,2500,1800,2100,2300,2400,2600,2200,2700,3000,3500};
        double[] vendasV4 = {4000,4200,4500,3800,4100,4300,4400,4600,4200,4700,5000,5500};
        double[] vendasV5 = {6000,6200,6500,5800,6100,6300,6400,6600,6200,6700,7000,7500};

        for (int i = 0; i < 12; i++) {
            v1.setVendaMes(i, vendasV1[i]);
            v2.setVendaMes(i, vendasV2[i]);
            v3.setVendaMes(i, vendasV3[i]);
            v4.setVendaMes(i, vendasV4[i]);
            v5.setVendaMes(i, vendasV5[i]);
        }

        vendedores.add(v1); vendedores.add(v2); vendedores.add(v3);
        vendedores.add(v4); vendedores.add(v5);

        System.out.println("=== FUNCIONÁRIOS ===");
        for (Funcionario f : funcionarios) System.out.println(f);

        System.out.println("\n=== GERENTES ===");
        for (Gerente g : gerentes) System.out.println(g);

        System.out.println("\n=== VENDEDORES ===");
        for (Vendedor v : vendedores) System.out.println(v);

        System.out.println("\n--- Aplicando aumento de 10% ---");
        for (Funcionario f : funcionarios) f.aumentarSalario(10);
        for (Gerente g : gerentes) g.aumentarSalario(10);
        for (Vendedor v : vendedores) v.aumentarSalario(10);

        System.out.println("\n=== FUNCIONÁRIOS APÓS AUMENTO ===");
        for (Funcionario f : funcionarios) System.out.println(f);

        System.out.println("\n=== GERENTES APÓS AUMENTO ===");
        for (Gerente g : gerentes) System.out.println(g);

        System.out.println("\n=== VENDEDORES APÓS AUMENTO ===");
        for (Vendedor v : vendedores) System.out.println(v);

        System.out.println("\n=== USANDO CLASSE EMPRESA ===");
        Empresa empresa = new Empresa("12.345.678/0001-99", "TechCorp");
        for (Funcionario f : funcionarios) empresa.adicionarFuncionario(f);
        for (Gerente g : gerentes) empresa.adicionarFuncionario(g);
        for (Vendedor v : vendedores) empresa.adicionarFuncionario(v);

        empresa.mostrarFuncionarios();
    }
}
