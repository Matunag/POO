public class Sanduiche{

    private String nome;

    private float valor;

    private int calorias;

    private float proteinas;

    private float gorduras;

    private float carboidratos;

    private float fibras;

    public Sanduiche(String nome, float valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getTabelaNutricional(){
        return "\ncalorias: " + calorias + "\nproteinas: " + proteinas + "\ngorduras: " + gorduras + "\ncarboidratos: " + carboidratos + "\nfibras: " + fibras;
    }

    public float valor_com_taxa(float taxa){
        return this.valor+taxa;
    }
}