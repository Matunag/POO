class Contatos {
    String nome;
    String telefone;
    String instagram;
    String endereco;
    String email;
    String tipo;

    @Override
    public String toString() {
        return "Nome: "      + nome      + "\n" +
               "Telefone: "  + telefone  + "\n" +
               "Instagram: " + instagram + "\n" +
               "Endereço: "  + endereco  + "\n" +
               "Email: "     + email     + "\n" +
               "Tipo: "      + tipo;
    }
}