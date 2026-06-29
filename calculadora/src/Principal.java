import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * Classe principal do sistema.
 * Responsável por exibir o menu, ler as opções e delegar as ações para o Cofrinho.
 */
public class Principal {

    public static void main(String[] args) {

        // Garante que o separador decimal aceite ponto (.) no Scanner
        Locale.setDefault(Locale.US);

        Scanner teclado = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();

        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();

            // Tratamento de erro para evitar crash se o usuário digitar letra
            try {
                System.out.print("Opção: ");
                opcao = teclado.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite apenas números.");
                teclado.nextLine(); // limpa o buffer
                continue; // volta para o início do while
            }

            switch (opcao) {
                case 1:
                    adicionarMoeda(teclado, cofrinho);
                    break;
                case 2:
                    removerMoeda(teclado, cofrinho);
                    break;
                case 3:
                    cofrinho.listagemMoedas();
                    break;
                case 4:
                    double total = cofrinho.totalConvertido();
                    System.out.printf("Total convertido para Real: R$ %.2f%n", total);
                    break;
                case 0:
                    System.out.println("Encerrando o programa. Obrigado por usar o cofrinho!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        teclado.close();
    }

    /**
     * Apenas organiza a impressão do menu em um método separado.
     */
    private static void exibirMenu() {
        System.out.println("\n============================");
        System.out.println("      COFRINHO DE MOEDAS    ");
        System.out.println("============================");
        System.out.println("1 - Adicionar moeda");
        System.out.println("2 - Remover moeda");
        System.out.println("3 - Listar moedas");
        System.out.println("4 - Calcular total em Reais");
        System.out.println("0 - Encerrar");
    }

    /**
     * Fluxo de cadastro de uma nova moeda.
     */
    private static void adicionarMoeda(Scanner t, Cofrinho c) {
        System.out.println("\n--- Adicionar Moeda ---");
        int tipo = lerTipoMoeda(t);

        if (tipo == 0) {
            System.out.println("Tipo de moeda inválido. Operação cancelada.");
            return;
        }

        System.out.print("Digite o valor da moeda: ");
        double valor = t.nextDouble();

        Moeda moeda;

        switch (tipo) {
            case 1:
                moeda = new Real(valor);
                break;
            case 2:
                moeda = new Dolar(valor);
                break;
            case 3:
                moeda = new Euro(valor);
                break;
            default:
                // Não deveria chegar aqui, mas deixamos por segurança
                System.out.println("Tipo de moeda inválido.");
                return;
        }

        c.adicionar(moeda);
        System.out.println("Moeda adicionada com sucesso!");
    }

    /**
     * Fluxo de remoção de uma moeda já existente no cofrinho.
     * O usuário precisa informar tipo e valor exatamente como foi cadastrado.
     */
    private static void removerMoeda(Scanner t, Cofrinho c) {
        System.out.println("\n--- Remover Moeda ---");
        int tipo = lerTipoMoeda(t);

        if (tipo == 0) {
            System.out.println("Tipo de moeda inválido. Operação cancelada.");
            return;
        }

        System.out.print("Digite o valor exato da moeda a ser removida: ");
        double valor = t.nextDouble();

        boolean removida = c.removerPorTipoEValor(tipo, valor);

        if (removida) {
            System.out.println("Moeda removida com sucesso!");
        } else {
            System.out.println("Nenhuma moeda encontrada com esse tipo e valor.");
        }
    }

    /**
     * Pequeno método de apoio para reaproveitar o menu de escolha de moeda.
     */
    private static int lerTipoMoeda(Scanner t) {
        System.out.println("Escolha o tipo de moeda:");
        System.out.println("1 - Real");
        System.out.println("2 - Dólar");
        System.out.println("3 - Euro");
        System.out.print("Tipo: ");

        try {
            int tipo = t.nextInt();
            if (tipo < 1 || tipo > 3) {
                return 0; // inválido
            }
            return tipo;
        } catch (InputMismatchException e) {
            t.nextLine(); // limpa o buffer
            return 0;
        }
    }
}
