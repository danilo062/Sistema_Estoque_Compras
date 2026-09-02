import java.util.*;
public class Main {
    private static final List<Produto> produtos = new ArrayList<>();
    private static final Map<Integer, Produto> produtoId = new HashMap<>();
    private static int id = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();

            try{
                opcao = sc.nextInt();
                sc.nextLine();
            }catch(InputMismatchException e){
                System.out.println("Por favor, digite apenas números inteiros para o menu.");
                sc.nextLine();
                continue;
            }
            switch (opcao) {
                case 0 -> System.out.println("Saindo...");
                case 1 -> cadastrarProduto(sc);
                case 2 -> listarProdutos();
                case 3 -> atualizarProduto(sc);
                case 4 -> removerProduto();
                case 5 -> entradaSaida();
                case 6 -> consultarEstoque();
                case 7 -> estoqueBaixo();
                default -> System.out.println("opção inválida, tente novamente.");
            }

        }
    }
    public static void cadastrarProduto(Scanner sc) {
        try{
            System.out.println("Informe o nome do produto: ");
            String nome = sc.nextLine();
            if (nome.isEmpty()){
                System.out.println("Erro: o nome do produto não pode ser vazio");
                return;
            }
            boolean existe = false;
            for (Produto produto : produtos) {
                if(produto.getNome().equals(nome)){
                    existe = true;
                    break;
                }
            }
            if(existe){
                System.out.println("Erro: Produto já existente, tente novamente");
                return;
            }
            System.out.println("Informe o preço do produto: ");
            double preco = sc.nextDouble();

            System.out.println("Informe a quantidade do produto: ");
            int qtd = sc.nextInt();
            sc.nextLine();

            if (preco <= 0 || qtd <= 0) {
                System.out.println("Erro: Preço e quantidade devem ser maiores que zero!");
                return;
            }
            Produto novoProduto = new Produto(preco,qtd,nome,id++);
            produtoId.put(novoProduto.getId(), novoProduto);
            produtos.add(novoProduto);
            System.out.println("Produto cadastrado com sucesso! ID gerado: " + novoProduto.getId());
        } catch (Exception e) {
            System.out.println("Erro: Dados inválidos. Cadastro cancelado");
            sc.nextLine();
        }
    }
    public static void listarProdutos(){
    }
    private static void atualizarProduto(Scanner sc) {
    }
    private static void estoqueBaixo() {
    }

    private static void consultarEstoque() {
    }

    private static void removerProduto() {
    }

    private static void entradaSaida() {
    }
    public static void exibirMenu(){
        System.out.println("=======================");
        System.out.println("=== Sistema Estoque ===");
        System.out.println("=======================");
        System.out.println("(1) Cadastrar Produtos");
        System.out.println("(2) Listar Produtos");
        System.out.println("(3) Atualizar Produtos");
        System.out.println("(4) Remover Produtos");
        System.out.println("(5) Registrar entrada e saída de estoque");
        System.out.println("(6) Consultar estoque");
        System.out.println("(7) identificar prudutos abaixo do estoque mínimo");
        System.out.println("(0) Sair");
        System.out.println("Escolha uma opção: ");
    }
}