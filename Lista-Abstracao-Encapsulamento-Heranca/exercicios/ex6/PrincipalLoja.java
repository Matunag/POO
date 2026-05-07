import java.util.ArrayList;

public class PrincipalLoja {

    public static void main(String[] args) {

        ArrayList<Item> itens = new ArrayList<>();

        itens.add(new CD("Thriller", 1982, 42, "Clássico do pop", "Michael Jackson", 9));
        itens.add(new CD("Back in Black", 1980, 42, "Hard rock clássico", "AC/DC", 10));
        itens.add(new CD("Abbey Road", 1969, 47, "Obra-prima dos Beatles", "The Beatles", 17));
        itens.add(new CD("Nevermind", 1991, 49, "Marco do grunge", "Nirvana", 12));

        itens.add(new FilmeLoja("O Poderoso Chefão", 1972, 175, "Obra-prima do cinema", "Francis Ford Coppola"));
        itens.add(new FilmeLoja("Matrix", 1999, 136, "Ficção científica revolucionária", "Wachowski"));
        itens.add(new FilmeLoja("Interestelar", 2014, 169, "Viagem no espaço-tempo", "Christopher Nolan"));

        itens.add(new Jogo("The Last of Us", 2013, 1200, "Aventura pós-apocalíptica", 1, "PlayStation"));
        itens.add(new Jogo("Minecraft", 2011, 0, "Criatividade sem limites", 4, "PC/Console"));
        itens.add(new Jogo("FIFA 24", 2023, 90, "Simulação de futebol", 2, "Multi-plataforma"));

        System.out.println("=== CATÁLOGO DA LOJA ===\n");
        for (int i = 0; i < itens.size(); i++) {
            System.out.println(itens.get(i));

            if (itens.get(i) instanceof Jogo) {
                Jogo j = (Jogo) itens.get(i);
                System.out.println("  >> Plataforma: " + j.getPlataforma());
            }

            System.out.println();
        }
    }
}
