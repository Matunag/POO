public class Serie extends ProgramaTV {
    private int temporadas;
    private int episodios;

    public Serie(String nome, String categoria, int temp, int eps) {
        super(nome, categoria);
        this.temporadas = temp;
        this.episodios = eps;
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    @Override
    public String toString() {
        String programa = codigo + "-" + nome + " (" + categoria + ")\n";
        programa = programa + "Diretor : " + diretor +"\n";
        programa = programa + temporadas + " Temporadas \n";
        programa = programa + episodios + " Episódios \n";
        programa = programa + "Artistas : \n";
        for (int i=0;i<artistas.size();i++) {
            programa = programa + artistas.get(i) + "\n";
        }
        return programa;
    }
}
