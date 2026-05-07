public class Main {
    public static void main(String[] args) {

        Endereco end1 = new Endereco("Rua das Flores", 123, "Centro", "Apto 45", "SP", "São Paulo");
        Endereco end2 = new Endereco("Avenida Brasil", 456, "Jardim América", "Casa", "RJ", "Rio de Janeiro");
        Endereco end3 = new Endereco("Rua Sete de Setembro", 789, "Bela Vista", "Sala 2", "MG", "Belo Horizonte");

        Cliente cliente1 = new Cliente("Carlos Silva");
        cliente1.setCpf("123.456.789-00");
        cliente1.setEndereco(end1);

        Cliente cliente2 = new Cliente("Ana Souza");
        cliente2.setCpf("987.654.321-00");
        cliente2.setEndereco(end2);

        Cliente cliente3 = new Cliente("Pedro Lima");
        cliente3.setCpf("456.123.789-00");
        cliente3.setEndereco(end3);

        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println(cliente3);
    }
}