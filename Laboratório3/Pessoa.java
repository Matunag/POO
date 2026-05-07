class Pessoa {
    private String nome;
    private int idade;
    private String sexo;
    private String telefone;

    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public String getSexo() {
        return this.sexo;
    }

    public String getTelefone() {
        return this.telefone;
    }

    public void setNome(String nome) {
        this.nome = nome;
        return;
    }

    public void setIdade(int idade) {
        this.idade = idade;
        return;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
        return;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
        return;
    }

    public String getDados() {
        return "\nNome: " + nome + ", idade: " + idade + ", sexo: " + sexo + ", telefone: " + telefone;
    }
}