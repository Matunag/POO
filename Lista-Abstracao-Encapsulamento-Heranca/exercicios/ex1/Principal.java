public class Principal {

    public static void main(String[] args) {

        Aluno aluno = new Aluno("Carlos Silva");

        aluno.matricular(1001, "Ciência da Computação", 2024);

        System.out.println(aluno);

        aluno.setCurso("Sistemas de Informação");
        aluno.setAno(2025);

        System.out.println(aluno);
    }
}
