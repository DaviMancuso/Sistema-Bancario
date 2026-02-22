import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner enter = new Scanner(System.in);
        System.out.println("Digite o nome completo do titular: ");
        String nome = enter.nextLine();
        System.out.println("Digite o número da conta: ");

        String numeroStr;
        while (true) {
            numeroStr = enter.nextLine();
            if (numeroStr.matches("\\d+")) break;
            System.out.println("Digite apenas números:");
        }
        int numero = Integer.parseInt(numeroStr);

        ContaBancaria conta = new ContaBancaria(nome, numero);

        int opcao = -1;

        while (opcao != 0) {

            // MENU
            System.out.println("*** BANCO ***");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Ver Saldo");
            System.out.println("4 - Ver informações");
            System.out.println("0 - Sair");
            System.out.println("***********");

            String entrada = enter.nextLine();

            if (!entrada.matches("\\d+")) { // Verifica se é só número
                System.out.println("Digite apenas números!");
                continue;
            }

            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1: {
                    double valor = InputUtils.lerValor(enter, "Digite o Valor que deseja depositar: ");
                    enter.nextLine();
                    conta.depositar(valor);
                    break;
                }


                case 2: {
                    double valor = InputUtils.lerValor(enter, "Digite o valor que deseja sacar: ");
                    enter.nextLine();
                    conta.sacar(valor);
                    break;
                }

                case 3: {
                    conta.vb();
                    break;
                }

                case 4: {
                    conta.status();
                    break;
                }
                case 0 : {
                    System.out.println("Saindo...");
                    break;
                }
                default: {
                    System.out.println("Opção inválida!");
                    break;
                }

            }

        }
        enter.close();
    }
}