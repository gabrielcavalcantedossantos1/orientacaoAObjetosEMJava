import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    static ContaBancaria dados = new ContaBancaria();

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("Digite:");
            System.out.println("1 - Para criar uma conta bancária");
            System.out.println("2 - Para consultar os dados da conta bancária");
            System.out.println("3 - Para sacar da conta bancária");
            System.out.println("4 - Para sair\n");
            opcao = scanner.nextInt();

            if (opcao <= 0) {
                System.out.println("Opção inválida! Digite novamente.");
                return;
            }

            if (opcao == 1) {
                setDadosContaBancaria();
            } else if (opcao == 2) {
                getDadosContaBancaria();
            } else if (opcao == 3) {
                sacarContaBancaria();
            }

        } while (opcao != 4);
    }

    public static void setDadosContaBancaria() {
        scanner.nextLine();

        System.out.println("Digite o nome do titular da conta bancária:");
        String titular = scanner.nextLine();
        System.out.println("Digite o saldo da conta bancária:");
        double saldo = scanner.nextDouble();

        dados.setDados(titular, saldo);
        System.out.println("Conta bancária criada com sucesso!");
    }

    public static void getDadosContaBancaria() {
        System.out.println("Dados da conta bancária:");
        dados.getDados();
    }

    public static void sacarContaBancaria() {
        System.out.println("Digite o valor a ser sacado da conta bancária:");
        double saldo = scanner.nextDouble();

        dados.sacar(saldo);
    }
}