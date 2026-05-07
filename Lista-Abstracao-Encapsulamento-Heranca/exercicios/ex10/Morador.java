public class Morador {

    private String nome;
    private String cpf;
    private String celular;
    private String dataNascimento;
    private String sexo;
    private String bloco;
    private int apartamento;
    private String codigoAcesso;
    private int codigoSequencial;

    private static int sequencia = 0;

    public Morador(String nome, String cpf, String celular, String dataNascimento,
                   String sexo, String bloco, int apartamento, String codigoAcesso) {
        sequencia++;
        this.codigoSequencial = sequencia;
        this.nome = nome;
        this.cpf = cpf;
        this.celular = celular;
        this.dataNascimento = dataNascimento;
        this.sexo = sexo;
        this.bloco = bloco;
        this.apartamento = apartamento;
        this.codigoAcesso = codigoAcesso;
    }

    public static int getSequencia() { return sequencia; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }

    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public String getBloco() { return bloco; }
    public void setBloco(String bloco) { this.bloco = bloco; }

    public int getApartamento() { return apartamento; }
    public void setApartamento(int apartamento) { this.apartamento = apartamento; }

    public String getCodigoAcesso() { return codigoAcesso; }
    public void setCodigoAcesso(String codigoAcesso) { this.codigoAcesso = codigoAcesso; }

    public int getCodigoSequencial() { return codigoSequencial; }

    @Override
    public String toString() {
        return "=== Morador #" + codigoSequencial + " ===" +
               "\nNome: " + nome +
               "\nCPF: " + cpf +
               "\nCelular: " + celular +
               "\nData de Nascimento: " + dataNascimento +
               "\nSexo: " + sexo +
               "\nBloco: " + bloco +
               "\nApartamento: " + apartamento +
               "\nCódigo de Acesso: " + codigoAcesso;
    }
}
