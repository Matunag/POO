public class Curso {
    private String nome;
    private int id;
    private int duracao;
    private String instituto;

    public Curso(String nome, int id, int duracao, String instituto) {
        this.nome = nome;
        this.id = id;
        this.duracao = duracao;
        this.instituto = instituto;
    }

    public String getNome() {
        return nome;
    }

    public int getDuracao() {
        return duracao;
    }

    public int getId() {
        return id;
    }

    public String getInstituto() {
        return instituto;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public void setInstituto(String instituto) {
        this.instituto = instituto;
    }
}
