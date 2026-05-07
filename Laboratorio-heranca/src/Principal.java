import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {
        ArrayList <ProgramaTV> programas = new ArrayList <ProgramaTV>();

        ProgramaTV p = new ProgramaTV("O outro lado do paraíso","Novela");
        p.diretor = new Pessoa("Diretor 1", "Brasileiro");
        p.setArtistas(new Pessoa("Artista 1", "Brasileiro"));
        p.setArtistas(new Pessoa("Artista 2", "Brasileiro"));
        programas.add(p);

        p = new ProgramaTV("Orgulho e Paixão","Novela");
        p.diretor = new Pessoa("Diretor 2", "Brasileiro");
        p.setArtistas(new Pessoa("Artista 3", "Brasileiro"));
        p.setArtistas(new Pessoa("Artista 4", "Brasileiro"));
        programas.add(p);

        p = new ProgramaTV("Marley e eu","Filme");
        p.diretor = new Pessoa("Diretor 3", "Brasileiro");
        p.setArtistas(new Pessoa("Artista 5", "Brasileiro"));
        p.setArtistas(new Pessoa("Artista 6", "Brasileiro"));
        programas.add(p);

        p = new ProgramaTV("Show Ivete Sangalo","Show");
        p.diretor = new Pessoa("Diretor 4", "Brasileiro");
        p.setArtistas(new Pessoa("Artista 7", "Brasileiro"));
        p.setArtistas(new Pessoa("Artista 8", "Brasileiro"));
        programas.add(p);

        Serie s = new Serie("Breaking Bad", "Drama", 5, 62);
        s.setDiretor(new Pessoa("Vince Gilligan", "Americano"));
        s.setArtistas(new Pessoa("Bryan Cranston", "Americano"));
        s.setArtistas(new Pessoa("Aaron Paul", "Americano"));
        programas.add(s);

        s = new Serie("Stranger Things", "Ficção Científica", 4, 34);
        s.setDiretor(new Pessoa("Matt Duffer", "Americano"));
        s.setArtistas(new Pessoa("Millie Bobby Brown", "Britânica"));
        s.setArtistas(new Pessoa("Finn Wolfhard", "Canadense"));
        programas.add(s);

        s = new Serie("The Last of Us", "Ação", 2, 19);
        s.setDiretor(new Pessoa("Craig Mazin", "Americano"));
        s.setArtistas(new Pessoa("Pedro Pascal", "Chileno"));
        s.setArtistas(new Pessoa("Bella Ramsey", "Britânica"));
        programas.add(s);

        for (int i=0;i<programas.size();i++) {
            System.out.println(programas.get(i));
        }

    }

}
