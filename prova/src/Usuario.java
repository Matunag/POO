import java.util.List;

public class Usuario {
    private String nome;
    private String email;
    private String senha;
    private List<Evento> eventos;

    public Usuario(String nome, String email, String senha, List<Evento> eventos) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.eventos = eventos;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public List<Evento> getEventos() {
        return eventos;
    }

    public void setEventos(List<Evento> eventos) {
        this.eventos = eventos;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", senha='" + senha + '\'' +
                ", eventos=" + eventos +
                '}';
    }
}
