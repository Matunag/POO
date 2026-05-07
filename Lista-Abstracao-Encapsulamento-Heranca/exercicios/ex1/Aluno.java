public class Aluno {

    private String nome;
    private int matricula;
    private int ano;
    private String curso;

    Aluno(String nome) {
        this.nome = nome;
    }

    public void matricular(int matricula, String curso, int ano) {
        this.matricula = matricula;
        this.ano = ano;
        this.curso = curso;
    }

    public String toString() {
        return "Aluno : " + nome + " - Matricula : " + matricula + " - Curso : " + curso + " - " + ano;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getNome() { return nome; }
    public int getMatricula() { return matricula; }
    public int getAno() { return ano; }
    public String getCurso() { return curso; }
}
