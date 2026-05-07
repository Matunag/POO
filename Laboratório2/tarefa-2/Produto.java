public class Produto {
    String id;
    String nome;
    int qtd;
    String tipo;
    float valor;

    public Produto(String id){
        this.id = id;
    }

    public Produto(String id, String nome){
        this.id = id;
        this.nome = nome;
    }

    public Produto(String id, String nome, int qtd){
        this.id = id;
        this.nome = nome;
        this.qtd = qtd;
    }

    public Produto(String id, String nome, int qtd, String tipo, float valor){
        this.id = id;
        this.nome = nome;
        this.qtd = qtd;
        this.tipo = tipo;
        this.valor = valor;
    }

    void vender(int qtd){
        if (this.qtd < qtd){
            System.out.println("Estoque insuficiente");
            return;
        }
        this.qtd -= qtd;
        System.out.println("A valor total foi de " + qtd * this.valor + "reais");
        return;
    }

    void comprar(int qtd, float valor){
        this.qtd += qtd;
        this.valor = valor;
    }

    void comprar(int qtd){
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
