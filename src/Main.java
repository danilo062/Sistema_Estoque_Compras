import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        List<String> produtos = new ArrayList<>();

        while (opcao != 0) {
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
            opcao = sc.nextInt();
            switch (opcao) {
                case 0:
                    System.out.println("Saindo...");
                    break;
                case 1:

                    break;

                case 2:

                    break;

                case 3:

                    break;

                case 4:

                    break;

                case 5:

                    break;

                case 6:

                    break;

                case 7:

                    break;

                default:
                    System.out.println("opção inválida, tente novamente.");

            }

        }
    }
}