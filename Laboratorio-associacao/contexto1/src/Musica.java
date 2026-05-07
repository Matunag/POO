import java.util.List;

public class Musica {
    private String nome;
    private String tipo;
    private int ano;
    private List<Compositor> compositores;

    public Musica(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public List<Compositor> getCompositores() {
        return compositores;
    }

    public void setCompositores(List<Compositor> compositores) {
        this.compositores = compositores;
    }

    @Override
    public String toString() {
        return "Musica{" +
                "nome='" + nome + '\'' +
                ", tipo=" + tipo +
                ", ano=" + ano +
                ", compositores=" + compositores +
                '}';
    }
}
