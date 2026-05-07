public class Livro {

    private String titulo;
    private int codigo;
    private Pessoa autor;
    private String editora;
    private String edicao;
    private int ano;
    private String local;
    private String genero;

    private static int totalLivros = 0;
    private static int[] totaisPorGenero = new int[5];
    private static String[] nomeGeneros = new String[5];
    private static int numGeneros = 0;

    public Livro(int codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        totalLivros++;
    }

    private void registrarGenero(String genero) {
        for (int i = 0; i < numGeneros; i++) {
            if (nomeGeneros[i].equalsIgnoreCase(genero)) {
                totaisPorGenero[i]++;
                return;
            }
        }
        if (numGeneros < 5) {
            nomeGeneros[numGeneros] = genero;
            totaisPorGenero[numGeneros] = 1;
            numGeneros++;
        }
    }

    public String getReferencia() {
        return autor.getNomeFormatado() + ". " +
               titulo + ". " +
               edicao + ". " +
               local + ": " +
               editora + ", " +
               ano + ".";
    }

    public static int getTotalLivros() { return totalLivros; }

    public static void mostrarTotaisPorGenero() {
        System.out.println("=== Totais por gênero ===");
        for (int i = 0; i < numGeneros; i++) {
            System.out.println(nomeGeneros[i] + ": " + totaisPorGenero[i]);
        }
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public Pessoa getAutor() { return autor; }
    public void setAutor(Pessoa autor) { this.autor = autor; }

    public String getEditora() { return editora; }
    public void setEditora(String editora) { this.editora = editora; }

    public String getEdicao() { return edicao; }
    public void setEdicao(String edicao) { this.edicao = edicao; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) {
        this.genero = genero;
        registrarGenero(genero);
    }

    @Override
    public String toString() {
        return "Código: " + codigo + "\n" +
               "Título: " + titulo + "\n" +
               "Gênero: " + genero + "\n" +
               "Referência: " + getReferencia();
    }
}
