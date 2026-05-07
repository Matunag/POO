import java.util.ArrayList;

public class ProgramaTV {

    protected int codigo;
    protected String nome;
    protected ArrayList <Pessoa> artistas = new ArrayList <Pessoa>();
    protected Pessoa diretor;
    protected String categoria;
    protected static int sequencia;

    ProgramaTV(String nome, String categoria) {
        sequencia++;
        this.codigo = sequencia;
        this.nome = nome;
        this.categoria = categoria;
    }

    void setDiretor(Pessoa diretor){
        this.diretor = diretor;
    }

    void setArtistas(Pessoa artista) {
        artistas.add(artista);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Pessoa> getArtistas() {
        return artistas;
    }

    public Pessoa getDiretor() {
        return diretor;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String toString() {
        String programa = codigo + "-" + nome + " (" + categoria + ")\n";
        programa = programa + "Diretor : " + diretor +"\n";
        programa = programa + "Artistas : \n";
        for (int i=0;i<artistas.size();i++) {
            programa = programa + artistas.get(i) + "\n";
        }
        return programa;
    }

}