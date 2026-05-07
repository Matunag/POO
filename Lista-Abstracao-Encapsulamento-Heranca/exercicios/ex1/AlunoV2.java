public class AlunoV2 {

    private String nome;
    private int matricula;
    private int ano;
    private Curso curso;  // agora é um objeto Curso, não String

    AlunoV2(String nome) {
        this.nome = nome;
    }

    public void matricular(int matricula, Curso curso, int ano) {
        this.matricula = matricula;
        this.ano = ano;
        this.curso = curso;
    }

    public String toString() {
        return "Aluno : " + nome + " - Matricula : " + matricula + " - Curso : " + curso + " - " + ano;
    }

    public void setCurso(Curso curso) { this.curso = curso; }
    public void setAno(int ano) { this.ano = ano; }
    public String getNome() { return nome; }
    public int getMatricula() { return matricula; }
    public int getAno() { return ano; }
    public Curso getCurso() { return curso; }
}
