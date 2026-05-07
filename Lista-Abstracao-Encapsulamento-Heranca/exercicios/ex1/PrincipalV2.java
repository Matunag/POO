public class PrincipalV2 {

    public static void main(String[] args) {

        Curso cc = new Curso("CC", "Ciência da Computação");
        Curso si = new Curso("SI", "Sistemas de Informação");

        AlunoV2 aluno = new AlunoV2("Carlos Silva");
        aluno.matricular(1001, cc, 2024);
        System.out.println(aluno);

        aluno.setCurso(si);
        aluno.setAno(2025);
        System.out.println(aluno);
    }
}
