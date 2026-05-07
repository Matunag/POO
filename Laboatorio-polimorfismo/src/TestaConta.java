public class TestaConta {

    public static void main(String[] args) {

        System.out.println("  EXERCÍCIO 5/6 - Referências do tipo Conta (polimorfismo)");

        Conta c1 = new ContaCorrente(1001, new Cliente("Ana Paula", "61-99001-0001"));
        Conta c2 = new ContaPoupanca(2001, new Cliente("Bruno Lima", "61-99002-0002"));

        c1.depositar(500.00);
        System.out.println(c1);
        c1.sacar(100.00);
        System.out.println(c1);

        c2.depositar(500.00);
        System.out.println(c2);

        c2.sacar(100.00);
        System.out.println(c2);

        System.out.println("  EXERCÍCIO 7 - atualizaSaldo com casting");

        ((ContaPoupanca) c2).atualizaSaldo(1.5);
        System.out.println(c2);

        System.out.println("  EXERCÍCIO 8 - Declaração com tipo próprio (sem casting)");

        ContaCorrente cc1 = new ContaCorrente(1002, new Cliente("Carlos Souza", "61-99003-0003"));
        ContaPoupanca cp1 = new ContaPoupanca(2002, new Cliente("Daniela Reis", "61-99004-0004"));

        cc1.depositar(800.00);
        System.out.println(cc1);

        cc1.sacar(200.00);
        System.out.println(cc1);

        cp1.depositar(800.00);
        System.out.println(cp1);

        // Sem casting necessário agora:
        cp1.atualizaSaldo(2.0);
        System.out.println(cp1);

        System.out.println("  EXERCÍCIO 9/10 - Método transferir entre contas");

        ContaCorrente cc2 = new ContaCorrente(1003, new Cliente("Eduardo Melo", "61-99005-0005"));
        ContaPoupanca cp2 = new ContaPoupanca(2003, new Cliente("Fernanda Costa", "61-99006-0006"));

        cc2.depositar(1000.00);
        cp2.depositar(1000.00);

        System.out.println("\nAntes da transferência:");
        System.out.println(cc2);
        System.out.println(cp2);

        System.out.println("\nTransferindo R$ 300 de ContaCorrente → ContaPoupanca:");
        cc2.transferir(300.00, cp2);
        System.out.println(cc2);
        System.out.println(cp2);

        System.out.println("\nTransferindo R$ 150 de ContaPoupanca → ContaCorrente:");
        cp2.transferir(150.00, cc2);
        System.out.println(cc2);
        System.out.println(cp2);

        System.out.println("  EXERCÍCIO 11/12 - ContaSalario");

        ContaSalario cs1 = new ContaSalario(3001, new Cliente("Gabriel Nunes", "61-99007-0007"));
        ContaSalario cs2 = new ContaSalario(3002, new Cliente("Helena Dias", "61-99008-0008"));

        cs1.depositar(2000.00);
        System.out.println(cs1);

        cs1.sacar(500.00);
        System.out.println(cs1);

        cs2.depositar(1500.00);
        System.out.println(cs2);

        System.out.println("  EXERCÍCIO 13 - Transferências entre tipos diferentes");

        System.out.println("\nContaSalario → ContaCorrente:");
        cs1.transferir(300.00, cc1);
        System.out.println("Saldo cs1 (Salário):   " + cs1);
        System.out.println("Saldo cc1 (Corrente):  " + cc1);

        System.out.println("\nContaCorrente → ContaSalario:");
        cc1.transferir(200.00, cs1);
        System.out.println("Saldo cc1 (Corrente):  " + cc1);
        System.out.println("Saldo cs1 (Salário):   " + cs1);

        System.out.println("\nContaSalario → ContaPoupanca:");
        cs2.transferir(400.00, cp1);
        System.out.println("Saldo cs2 (Salário):   " + cs2);
        System.out.println("Saldo cp1 (Poupança):  " + cp1);

        System.out.println("\nContaPoupanca → ContaSalario:");
        cp1.transferir(200.00, cs2);
        System.out.println("Saldo cp1 (Poupança):  " + cp1);
        System.out.println("Saldo cs2 (Salário):   " + cs2);

        System.out.println("  RESUMO FINAL - toString de todas as contas");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(cc1);
        System.out.println(cp1);
        System.out.println(cc2);
        System.out.println(cp2);
        System.out.println(cs1);
        System.out.println(cs2);
    }
}