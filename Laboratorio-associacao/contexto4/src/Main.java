public class Main {
    public static void main(String[] args) {

        Endereco endEmp1 = new Endereco("Avenida Paulista", 1000, "Bela Vista", "Andar 10", "SP", "São Paulo");
        Endereco endEmp2 = new Endereco("Rua do Comércio", 250, "Centro", "Sala 5", "RJ", "Rio de Janeiro");

        Empresa empresa1 = new Empresa("Tech Solutions Ltda");
        empresa1.setCnpj("12.345.678/0001-99");
        empresa1.setEndereco(endEmp1);

        Empresa empresa2 = new Empresa("Comércio Global S.A");
        empresa2.setCnpj("98.765.432/0001-11");
        empresa2.setEndereco(endEmp2);

        Empregado emp1 = new Empregado("Carlos Silva");
        emp1.setMatricula(1001);
        emp1.setEmpresa(empresa1);

        Empregado emp2 = new Empregado("Ana Souza");
        emp2.setMatricula(1002);
        emp2.setEmpresa(empresa1);

        Empregado emp3 = new Empregado("Pedro Lima");
        emp3.setMatricula(2001);
        emp3.setEmpresa(empresa2);

        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
    }
}