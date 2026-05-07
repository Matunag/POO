import javax.swing.JOptionPane;


public static void main(String[] args) {
    Conta[] contas = new Conta[100];
    int totalContas = 0;

    while (true) {
        String strNumero = JOptionPane.showInputDialog(null,
                "Digite o número da conta (0 para encerrar):",
                "Cadastro de Contas", JOptionPane.QUESTION_MESSAGE);

        if (strNumero == null) break;

        int numero = Integer.parseInt(strNumero.trim());
        if (numero == 0) break;

        String nome = JOptionPane.showInputDialog(null,
                "Nome do cliente:",
                "Cadastro de Contas", JOptionPane.QUESTION_MESSAGE);

        String telefone = JOptionPane.showInputDialog(null,
                "Telefone do cliente:",
                "Cadastro de Contas", JOptionPane.QUESTION_MESSAGE);

        String[] tipos = {"1 - Conta Corrente", "2 - Conta Salário", "3 - Conta Poupança"};
        int tipoConta = JOptionPane.showOptionDialog(null,
                "Escolha o tipo de conta:",
                "Tipo de Conta",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                tipos,
                tipos[0]);

        if (tipoConta == JOptionPane.CLOSED_OPTION) break;

        String strSaldo = JOptionPane.showInputDialog(null,
                "Saldo inicial da conta (R$):",
                "Cadastro de Contas", JOptionPane.QUESTION_MESSAGE);
        if (strSaldo == null) break;
        double saldoInicial = Double.parseDouble(strSaldo.replace(",", ".").trim());

        Cliente cliente = new Cliente(nome, telefone);
        Conta conta;

        switch (tipoConta) {
            case 0:
                conta = new ContaCorrente(numero, cliente);
                break;
            case 1:
                conta = new ContaSalario(numero, cliente);
                break;
            default: // 2 = Poupança
                conta = new ContaPoupanca(numero, cliente);
                break;
        }

        conta.setSaldo(saldoInicial);
        contas[totalContas] = conta;
        totalContas++;

        JOptionPane.showMessageDialog(null,
                "Conta cadastrada com sucesso!\n" + conta.toString(),
                "Sucesso", JOptionPane.INFORMATION_MESSAGE);

        if (totalContas >= contas.length) {
            JOptionPane.showMessageDialog(null,
                    "Limite máximo de contas atingido.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            break;
        }
    }

    if (totalContas == 0) {
        JOptionPane.showMessageDialog(null,
                "Nenhuma conta cadastrada.",
                "Resultado", JOptionPane.INFORMATION_MESSAGE);
    } else {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Contas Cadastradas (").append(totalContas).append(") ===\n\n");
        for (int i = 0; i < totalContas; i++) {
            sb.append(i + 1).append(") ").append(contas[i].toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null,
                sb.toString(),
                "Relatório Final", JOptionPane.INFORMATION_MESSAGE);
    }
}

