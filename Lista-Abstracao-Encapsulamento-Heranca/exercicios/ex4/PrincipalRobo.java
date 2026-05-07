public class PrincipalRobo {

    public static void main(String[] args) {

        Robo r1 = new Robo(1, 100.0);
        Robo r2 = new Robo(2, 50.0);

        System.out.println(r1);
        System.out.println(r2);

        r1.ligar();
        System.out.println(r1);

        r1.andar(5, 3);
        System.out.println(r1);

        r1.aspirar(30);
        System.out.println(r1);

        r1.aspirar(50);
        System.out.println(r1);

        r1.aspirar(30); // deve atingir limite
        System.out.println(r1);

        r2.andar(2, 2); // deve avisar que está desligado
        System.out.println(r2);

        r2.ligar();
        System.out.println(r2);

        r2.andar(10, 5);
        System.out.println(r2);

        r2.aspirar(20);
        System.out.println(r2);

        r2.parar();
        System.out.println(r2);

        r2.desligar();
        System.out.println(r2);
    }
}
