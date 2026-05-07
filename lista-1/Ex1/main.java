void main() {
    String nome = "Filipe Campos Matunaga Batista";
    Aluno a1 = new Aluno(nome);
    Curso ES = new Curso("Engenharia de Software", 1, 9, "INF");
    Curso CC = new Curso("Ciência da Computação", 2, 10, "INF");
    a1.matricular(202503289, ES, 2025);
    System.out.println(a1);
    a1.setCurso(CC);
    a1.setAno(2024);
    System.out.println(a1);

}