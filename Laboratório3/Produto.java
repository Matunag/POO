public class Produto {
    private int id;
    private String nome;
    private int qtd;
    private String tipo;
    private float valor;
    public static int contador = 0;

    public Produto(){
        Produto.contador++;
        this.id = Produto.contador;
    }

    public Produto(String nome){
        Produto.contador++;
        this.id = Produto.contador;
        this.nome = nome;
    }

    public Produto(String nome, int qtd){
        Produto.contador++;
        this.id = Produto.contador;
        this.nome = nome;
        this.qtd = qtd;
    }

    public Produto(String nome, int qtd, String tipo, float valor){
        Produto.contador++;
        this.id = Produto.contador;
        this.nome = nome;
        this.qtd = qtd;
        this.tipo = tipo;
        this.valor = valor;
    }

    public void vender(int qtd){
        if (this.qtd < qtd){
            System.out.println("Estoque insuficiente");
            return;
        }
        this.qtd -= qtd;
        System.out.println("A valor total foi de " + qtd * this.valor + "reais");
        return;
    }

    public void comprar(int qtd, float valor){
        this.qtd += qtd;
        this.valor = valor;
    }

    public void comprar(int qtd){
        this.qtd += qtd;
    }

    @Override
    public String toString() {
        return "Produto{id='" + id + "', nome='" + nome + "', qtd=" + qtd + ", tipo='" + tipo + "', valor=" + valor + "}";
    }

    void inserir(String nome, int qtd, String tipo, float valor){
        this.nome = nome;
        this.qtd = qtd;
        this.tipo = tipo;
        this.valor = valor;
    }

    Boolean igual(Produto produto) {
        if (this.nome == null || this.tipo == null) return false;
        if (produto.nome == null || produto.tipo == null) return false;
        return produto.nome.equals(this.nome) && produto.tipo.equals(this.tipo);
    }

}
