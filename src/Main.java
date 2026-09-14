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
                case 4 -> removerProduto(sc);
                case 5 -> entradaSaida(sc);
                case 6 -> consultarEstoque(sc);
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
            for (Produto produto : produtos) {
                if(produto.getNome().equals(nome)){
                    System.out.println("Produto já existente, tente novamente.");
                    return;
                }
            }

            System.out.println("Informe o preço do produto: ");
            double preco = sc.nextDouble();
            sc.nextLine();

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
        if (produtoId.isEmpty()){
            System.out.println("Nenhum produto cadastrado, tente novamente");
            return;
        }
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }
    }
    private static void atualizarProduto(Scanner sc) {
        int id;
        Produto p;

            try{
                System.out.println("Digite o ID do produto: ");
                id = sc.nextInt();
                sc.nextLine();

                p = produtoId.get(id);

                if (p == null) {
                    System.out.println("Produto não existente, tente novamente");
                    return;
                }
            }catch (InputMismatchException e){
                System.out.println("Por favor, digite apenas números inteiros para o menu.");
                sc.nextLine();
                return;
            }
            int opcao = -1;
            while (opcao != 0) {
                menuAtualizar(p);
                try {
                    opcao = sc.nextInt();
                    sc.nextLine();
                } catch (InputMismatchException e) {
                    System.out.println("Por favor, digite apenas números inteiros para o menu.");
                    sc.nextLine();
                    continue;
                }

                switch (opcao){
                    case 0 -> System.out.println("Voltando ao menu principal...");
                    case 1 -> alterarNome(p,sc);
                    case 2 -> alterarQtd(p,sc);
                    case 3 -> alterarPreco(p,sc);
                    default -> System.out.println("Opção inválida, tente novamente.");
                }
        }

    }

    private static void alterarPreco(Produto p,Scanner sc) {
        double preco;
        try{
            System.out.println("Digite o novo valor do produto: ");
            preco = sc.nextDouble();
            sc.nextLine();
            if (preco <= 0) {
                System.out.println("Preço inválido, tente novamente.");
                return;
            }
            p.setPreco(preco);
            System.out.println("Produto alterado com sucesso! Preço atualizado: R$ " + p.getPreco());
        }catch (InputMismatchException e){
            System.out.println("Por favor, digite apenas números inteiros para o menu.");
            sc.nextLine();
        }
    }

    private static void alterarQtd(Produto p,Scanner sc ){
        int qtd;
        try{
            System.out.println("Digite a nova quantidade de estoque: ");
            qtd = sc.nextInt();
            sc.nextLine();
            if (qtd <= 0) {
                System.out.println("Quantidade inválida, tente novamente.");
                return;
            }
            p.setQuantidade(qtd);
            System.out.println("Produto alterado com sucesso! Estoque atual: " + p.getQuantidade());
        }catch (InputMismatchException e){
            System.out.println("Por favor, digite apenas números inteiros para o menu.");
            sc.nextLine();
        }
    }

    private static void alterarNome(Produto p,Scanner sc) {
        String nome;
        try{
            System.out.println("Digite o novo nome do produto: ");
            nome = sc.nextLine();
            if (nome.isEmpty()) {
                System.out.println("Nome inválido, tente novamente.");
                return;
            }

            for (Produto produto : produtos) {
                if(produto.getId() != p.getId() && produto.getNome().equalsIgnoreCase(nome)){
                    System.out.println("Produto já existente, tente novamente.");
                    return;
                }
            }
            p.setNome(nome);
            System.out.println("Produto alterado com sucesso! Nome atualizado: " + p.getNome());
        }catch (InputMismatchException e){
            System.out.println("Por favor, digite apenas números inteiros para o menu.");
            sc.nextLine();
        }
    }

    private static void estoqueBaixo() {
        if(produtoId.isEmpty()){
            System.out.println("Nenhum produto cadastrado, tente novamente.");
            return;
        }
        boolean encontrou = false;
        for(Produto p : produtos){
            if (p.getQuantidade() <= 5){
                System.out.println(p);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum produto está com estoque baixo no momento.");
        }
    }

    private static void consultarEstoque(Scanner sc) {
        if(produtoId.isEmpty()){
            System.out.println("Nenhum produto cadastrado, tente novamente.");
            return;
        }

        try{
            System.out.println("Digite o ID do produto que deseja consultar: ");
            int idBusca = sc.nextInt();
            sc.nextLine();

            Produto p =  produtoId.get(idBusca);

            if(p == null){
                System.out.println("Erro: Produto com ID " + idBusca + " não encontrado!");
                return;
            }
            System.out.println(p);

            if(p.getQuantidade() <= 5){
                System.out.println("STATUS: [ ALERTA: ESTOQUE BAIXO ]");
            }else{
                System.out.println("STATUS: [ NORMAL ]");
            }

        }catch (InputMismatchException e){
            System.out.println("Por favor, digite apenas números inteiros.");
            sc.nextLine();
        }


    }

    private static void removerProduto(Scanner sc) {
        if(produtoId.isEmpty()){
            System.out.println("Nenhum produto cadastrado, tente novamente.");
            return;
        }

        try{
            listarProdutos();

            System.out.println("Digite o ID do produto que deseja remover: ");
            int idBusca = sc.nextInt();
            sc.nextLine();

            Produto p = produtoId.get(idBusca);

            if(p == null){
                System.out.println("Erro: Produto com ID " + idBusca + " não encontrado!");
                return;
            }

            System.out.println("Tem certeza que deseja excluir " + p.getNome());
            System.out.println("(1) Sim | (2) Não");

            int opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {

                produtos.remove(p);
                produtoId.remove(idBusca);
                System.out.println("Produto removido com sucesso!");
            } else if (opcao == 2) {
                System.out.println("Operação cancelada.");
            } else {
                System.out.println("Opção inválida, tente novamente.");
            }
        }catch (InputMismatchException e){
            System.out.println("Por favor, digite apenas números inteiros.");
            sc.nextLine();
        }
    }

    private static void entradaSaida(Scanner sc) {
        if (produtoId.isEmpty()) {
            System.out.println("Nenhum produto cadastrado, tente novamente.");
            return;
        }

        try {
            System.out.println("Digite o ID do produto: ");
            int idBusca = sc.nextInt();
            sc.nextLine();

            Produto p = produtoId.get(idBusca);

            if (p == null) {
                System.out.println("Erro: Produto com ID " + idBusca + " não encontrado!");
                return;
            }

            System.out.println("Produto selecionado: " + p.getNome() + " | Estoque atual: " + p.getQuantidade());
            System.out.println("(1) Dar Entrada (Adicionar)");
            System.out.println("(2) Dar Saída (Remover)");
            System.out.println("(0) Cancelar");

            int opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 0) {
                System.out.println("Operação cancelada.");
                return;
            }
            if (opcao != 1 && opcao != 2) {
                System.out.println("Opção inválida, tente novamente.");
                return;
            }

            System.out.println("Digite a quantidade: ");
            int qtd = sc.nextInt();
            sc.nextLine();

            if (qtd <= 0) {
                System.out.println("Quantidade inválida! Apenas valores positivos são permitidos.");
                return;
            }
            if (opcao == 1) {
                p.setQuantidade(p.getQuantidade() + qtd);
                System.out.println("Entrada realizada com sucesso! Novo estoque: " + p.getQuantidade());
                return;
            }

            if (qtd > p.getQuantidade()) {
                System.out.println("Erro: Estoque insuficiente! Estoque atual: " + p.getQuantidade());
                return;
            }

            p.setQuantidade(p.getQuantidade() - qtd);
            System.out.println("Saída realizada com sucesso! Novo estoque: " + p.getQuantidade());

        } catch (InputMismatchException e) {
            System.out.println("Por favor, digite apenas números inteiros.");
            sc.nextLine();
        }
    }
    public  static void menuAtualizar(Produto p){
        System.out.println("=================");
        System.out.println("=== Modificar " + p.getNome() + " ===");
        System.out.println("=================");
        System.out.println("(1) Alterar nome");
        System.out.println("(2) Alterar quantidade");
        System.out.println("(3) Alterar preço");
        System.out.println("(0) Voltar ao menu principal");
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
        System.out.println("(7) identificar produtos abaixo do estoque mínimo");
        System.out.println("(0) Sair");
        System.out.println("Escolha uma opção: ");
    }
}