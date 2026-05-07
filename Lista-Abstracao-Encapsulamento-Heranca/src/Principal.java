public class Principal {
    public static void main(String[] args){
        Aluno a1 = new Aluno("Filipe Campos Matunaga Batista");
        a1.matricular(1, "Engenharia de Software", 2025);
        System.out.println(a1);
        a1.setCurso("Ciência da Computação");
        a1.setAno(2028);
        System.out.println(a1);

    }
}
