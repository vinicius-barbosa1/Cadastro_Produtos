
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static String nomeProduto = null;
    static double preco = 0;
    static int quantidade = 0;
    public static void main(String[] args) {


        //Produto produto = new Produto("x",0,0);
        Controle controleLista = new Controle();

        int opcao = 10;

        do{
            System.out.println("===== MENU DE CONTROLE DE PRODUTOS =====");
            System.out.println("1. Cadastrar produto perecível");
            System.out.println("2. Cadastrar produto não perecível");
            System.out.println("3. Listar todos os produtos");
            System.out.println("4. Pesquisar produto por código");
            System.out.println("5. Listar produtos perecíveis");
            System.out.println("6. Listar produtos não perecíveis");
            System.out.println("7. Exibir valor total em estoque");
            System.out.println("0. Sair");
            System.out.println("========================================");
            System.out.print("Digite sua opção: ");
            opcao = scanner.nextInt();

            switch (opcao){
                case 1:
                    System.out.println("Cadastro de Produto Perecível:");

                    try {
                        cadastroPadrao();
                        System.out.println("Digite a data de validade - dia/mes/ano em números (00/00/0000): ");
                        String dtValidade = scanner.next();
                        String padrao = "dd/MM/yyyy";
                        LocalDate dtValidadeData = verificarData(dtValidade, padrao);
                        if(dtValidadeData ==  null) {
                            System.out.println("Não foi possível finalizar o cadastro. Verifique a data.");
                            break;
                        }
                        Produto produto = new ProdutoPerecivel(nomeProduto, preco, quantidade, dtValidadeData);
                        controleLista.cadastrarProdutos(produto);
                        produto.exibirInformacoes();
                    }
                    catch (Exception e){
                        System.out.println("Impossivel cadastrar esse produto. Erro inesperado: " + e.getMessage());
                    }
                    teclaEnter();
                    break;

                case 2:
                    cadastroPadrao();
                    System.out.print("Digite a categoria: ");
                    String categoria = scanner.next();
                    Produto produtoNaoPerecivel = new ProdutoNaoPerecivel(nomeProduto, preco, quantidade, categoria);
                    controleLista.cadastrarProdutos(produtoNaoPerecivel);
                    produtoNaoPerecivel.exibirInformacoes();
                    teclaEnter();
                    break;
                case 3:
                    controleLista.listarProdutos();
                    teclaEnter();
                    break;
                case 4:
                    System.out.println("---Pesquisar por código---");
                    int cod = scanner.nextInt();
                    controleLista.pesquisarPorCodigo(cod);
                    teclaEnter();
                    break;
                case 5:
                    System.out.println("---Listar pereciveis---");
                    controleLista.listarPereciveis();
                    teclaEnter();
                    break;
                case 6:
                    System.out.println("---Listar NÃO pereciveis---");
                    controleLista.listarNaoPereciveis();
                    teclaEnter();
                    break;
                case 7:
                    System.out.println("---Exibir valor total estoque---");
                    System.out.println("O valor total do estoque válido é: R$" + controleLista.calcularValorTotalEstoque());
                    teclaEnter();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção Inválida!");

            }
        }while(opcao != 0);
    }

    public static void cadastroPadrao(){
        System.out.print("Nome do Produto: ");
        nomeProduto = scanner.next();

        System.out.print("Preço do Produto: ");
        preco = scanner.nextDouble();
        System.out.print("Quantidade em estoque: ");
        quantidade = scanner.nextInt();
    }

    public static LocalDate verificarData(String dataString, String padrao) {

        if (dataString == null || dataString.trim().isEmpty() || padrao == null || padrao.trim().isEmpty()) {
            System.err.println("Erro: A string da data ou o padrão de formatação estão vazios ou nulos.");
            return null;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(padrao);

        try {
            LocalDate dataValidade = LocalDate.parse(dataString, formatter);

            return dataValidade;

        } catch (DateTimeParseException e) {
            System.err.println("ERRO de formato: A data '" + dataString +
                    "' não está no padrão esperado '" + padrao + "'.");
            return null;
        }
    }

    public static void teclaEnter() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Tecle ENTER para continuar");
        scanner.nextLine();
    }

}
