import java.time.LocalDate;
import java.util.ArrayList;
public class Controle extends Produto {
    private ArrayList<Produto> listaProdutos = new ArrayList<>();
    Produto p = new Produto();
    public void cadastrarProdutos(Produto produto/*Passa o produto aqui como parametro para adicionar a lista*/){

        if (produto != null) {
            listaProdutos.add(produto);
            System.out.println("Produto '" + produto.getNome() + "' cadastrado com sucesso!");
        } else {
            System.out.println("Erro: Não foi possível cadastrar um produto nulo.");
        }
        // listaProdutos.add(/* produto que é instanciado na main*/);
    }

    public void /*Produto*/ pesquisarPorCodigo(int cod) {

        for(Produto produto : listaProdutos) {
            int codigo = produto.getCodigo();
            if(codigo == cod) {
                System.out.println("Produto Encontrado!");
                produto.exibirInformacoes();
            }else {
                //System.out.println("Produto não encontrado!");
            }
        }
    }

    public void listarProdutos() {
        System.out.println("-----Lista de Todos os Produtos-----");
        if (listaProdutos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for(Produto produto : listaProdutos) {
            produto.exibirInformacoes();
        }

    }

    public void listarPereciveis() {
        for(Produto produto : listaProdutos){
            if(produto instanceof ProdutoPerecivel){
                ProdutoPerecivel perecivel = (ProdutoPerecivel) produto;
                if (perecivel.getDataValidade() != null){
                    perecivel.exibirInformacoes();
                }
            }
        }
    }

    public void listarNaoPereciveis() {
        for(Produto produto : listaProdutos){
            if(produto instanceof ProdutoNaoPerecivel){
                ProdutoNaoPerecivel naoPerecivel = (ProdutoNaoPerecivel) produto;
                if (naoPerecivel.getCategoria() != null){
                    naoPerecivel.exibirInformacoes();
                }
            }
        }
    }

    public double calcularValorTotalEstoque() {
        double valorTotal = 0;
        LocalDate agora = LocalDate.now();
        for (Produto produto : listaProdutos){
            if(produto instanceof ProdutoPerecivel){
                ProdutoPerecivel perecivel = (ProdutoPerecivel) produto;
                if(perecivel.getDataValidade().isBefore(agora) || perecivel.getDataValidade() == null){
                    double valorProdutoVencido = produto.getPreco() * produto.getQuantidade();
                    valorTotal -= valorProdutoVencido;
                }
            }
            valorTotal += produto.calcularValorEstoque();
        }
        return valorTotal;
    }

}
