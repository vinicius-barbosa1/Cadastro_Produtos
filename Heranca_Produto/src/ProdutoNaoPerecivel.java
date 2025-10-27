public class ProdutoNaoPerecivel extends Produto{
    private String categoria;

    public ProdutoNaoPerecivel(String nome, double preco, int quantidade, String categoria){
        super(nome, preco, quantidade);
        this.categoria = categoria;
    }

    public String getCategoria(){
        return categoria;
    }

    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Categoria: " + this.categoria);
    }

}
