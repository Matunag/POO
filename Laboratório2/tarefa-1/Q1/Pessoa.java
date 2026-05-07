class Pessoa {
    String nome;
    int idade;
    String sexo;
    String telefone;

    String getDados() {
        return "\nNome: " + nome + ", idade: " + idade + ", sexo: " + sexo + ", telefone: " + telefone;
    }
}