import java.time.LocalDate;
public class ProdutoPerecivel extends Produto{
    private LocalDate dataValidade;


    public ProdutoPerecivel(String nome, double preco, int quantidade, LocalDate dataValidade){
        super(nome, preco, quantidade);
        this.dataValidade = dataValidade;
    }

    public LocalDate getDataValidade(){
        return dataValidade;
    }

    public double calcularValorEstoque(){
        if(LocalDate.now().isAfter(dataValidade)) {
            return 0;
        }
        return super.calcularValorEstoque();
    }

    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Data de Validade: " + this.dataValidade);
    }
}
