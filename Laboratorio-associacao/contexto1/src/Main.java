import java.util.List;

public class Main {
    public static void main(String[] args) {

        Compositor freddie = new Compositor("Freddie Mercury");
        freddie.setNacionalidade("britânica");

        Compositor brian = new Compositor("Brian May");
        brian.setNacionalidade("britânica");

        Compositor lennon = new Compositor("John Lennon");
        lennon.setNacionalidade("britânica");

        Compositor michael = new Compositor("Michael Jackson");
        michael.setNacionalidade("americana");

        Musica m1 = new Musica("Bohemian Rhapsody");
        m1.setAno(1975);
        m1.setTipo("rock");
        m1.setCompositores(List.of(freddie, brian));

        Musica m2 = new Musica("Imagine");
        m2.setAno(1971);
        m2.setTipo("pop");
        m2.setCompositores(List.of(lennon));

        Musica m3 = new Musica("Thriller");
        m3.setAno(1982);
        m3.setTipo("pop");
        m3.setCompositores(List.of(michael));

        System.out.println(m1);
        System.out.println(m2);
        System.out.println(m3);
    }
}