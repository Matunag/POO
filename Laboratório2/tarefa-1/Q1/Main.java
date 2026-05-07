public class Main {
    public static void main(String[] args) {

        Pessoa p1 = new Pessoa();
        p1.nome     = "Ana Silva";
        p1.idade    = 28;
        p1.sexo     = "F";
        p1.telefone = "(62) 99111-2233";

        Pessoa p2 = new Pessoa();
        p2.nome     = "Carlos Souza";
        p2.idade    = 34;
        p2.sexo     = "M";
        p2.telefone = "(11) 98765-4321";

        Pessoa p3 = new Pessoa();
        p3.nome     = "Julia Mendes";
        p3.idade    = 22;
        p3.sexo     = "F";
        p3.telefone = "(21) 91234-5678";

        System.out.println(p1.getDados());
        System.out.println(p2.getDados());
        System.out.println(p3.getDados());
    }
}