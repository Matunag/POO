public class Main {
    public static void main(String[] args) {

        Departamento depExatas = new Departamento("Ciências Exatas", "CEX");
        Departamento depHumanas = new Departamento("Ciências Humanas", "CHU");

        Curso cienciaDaComputacao = new Curso("Ciência da Computação");
        cienciaDaComputacao.setSigla("CC");
        cienciaDaComputacao.setDepartamento(depExatas);

        Curso engenhariaDeSoftware = new Curso("Engenharia de Software");
        engenhariaDeSoftware.setSigla("ES");
        engenhariaDeSoftware.setDepartamento(depExatas);

        Curso historia = new Curso("História");
        historia.setSigla("HIS");
        historia.setDepartamento(depHumanas);

        Aluno aluno1 = new Aluno("Carlos Silva");
        aluno1.setMatricula(20210001);
        aluno1.setAno(2021);
        aluno1.setCurso(cienciaDaComputacao);

        Aluno aluno2 = new Aluno("Ana Souza");
        aluno2.setMatricula(20220002);
        aluno2.setAno(2022);
        aluno2.setCurso(engenhariaDeSoftware);

        Aluno aluno3 = new Aluno("Pedro Lima");
        aluno3.setMatricula(20230003);
        aluno3.setAno(2023);
        aluno3.setCurso(historia);

        System.out.println(aluno1);
        System.out.println(aluno2);
        System.out.println(aluno3);
    }
}