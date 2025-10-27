public class Produto {
    protected int codigo;
    protected String nome;
    protected double preco;
    protected int quantidade;
    protected static int contadorCodigo = 0;

    public Produto() {
//		gerarCodigo();
        this.codigo = gerarCodigo();
        System.out.println("Produto foi criado.");
    }

    public Produto(String nome, double preco) {
        this();
        this.nome = nome;
        this.preco = preco;
    }

    public Produto(String nome, double preco, int quantidade) {
        this(nome, preco);
        this.quantidade = quantidade;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public static int gerarCodigo() {
        contadorCodigo += 1;
        return contadorCodigo;
    }

    public double calcularValorEstoque() {
        return quantidade*preco;
    }

    public void exibirInformacoes() {
        System.out.println("---Informações de: " + this.nome + "---");
        System.out.println("Código: " + this.codigo);
        System.out.println("Nome: " + this.nome);
        System.out.println("Preço: " + this.preco);
        System.out.println("Quantidade: " + this.quantidade);
    }

    public void adicionarUnidades(int qtd) {
        this.quantidade += qtd;
    }

    public void removerUnidades(int qtd) {
        if(this.quantidade >= qtd){
            this.quantidade -= qtd;
        } else{
            System.out.println("Quantidade insulficiente!");
        }
    }

}
