class Contatos {
    private String nome;
    private String telefone;
    private String instagram;
    private String endereco;
    private String email;
    private String tipo;

    public String getNome(){
        return this.nome;
    }
    public String getTelefone(){
        return this.telefone;
    }
    public String getInstagram(){
        return this.instagram;
    }
    public String getEndereco(){
        return this.endereco;
    }
    public String getEmail(){
        return this.email;
    }
    public String getTipo(){
        return this.tipo;
    }

    public void setNome(String nome){
        this.nome = nome;
        return;
    }
    public void setTelefone(String telefone){
        this.telefone = telefone;
        return;
    }
    public void setInstagram(String instagram){
        this.instagram = instagram;
        return;
    }
    public void setEndereco(String endereco){
        this.endereco = endereco;
        return;
    }
    public void setEmail(String email){
        this.email = email;
        return;
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
        return;
    }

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