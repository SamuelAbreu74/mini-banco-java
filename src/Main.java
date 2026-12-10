import java.util.Scanner;

public class Main {

    // Função que consulta o saldo
    public static void displayBalance(double balance) {
        System.out.println(String.format("\n O saldo atual da sua conta é: R$ %.2f \n", balance));
    }



    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int choice = 0;


        // Inicializar dados do cliente
        String clientName = "Samuel de Abreu Moisés";
        String accountType = "Corrente";
        double accountBalance = 0;


        // Menu de opções
        while (choice != 4) {

            System.out.println(String.format("""
                    **************************
                    Dados iniciais do cliente:
                    
                    Nome: %s
                    Tipo: %s
                    Saldo Atual: R$ %.2f
                    **************************
                    
                    """, clientName, accountType, accountBalance));

            System.out.println(""" 
                    Operações
                    
                    1- Consultar saldo
                    2- Receber valor (Depósito)
                    3- Transferir valor (Saque)
                    4- Sair
                    
                    Digite a opção desejada:
                    """);

            choice = input.nextInt();


            if(choice == 4) {
                System.out.println("Encerrando programa...");
                break;
            } else if (choice == 1) {
                // Visualização do saldo
                displayBalance(accountBalance);
            } else if (choice == 2) {
                double depositValue = 0;

                // Enquanto o valor for 0 ou negativo solicita o valor para depositar
                while (depositValue <= 0) {
                    // Recebe valor
                    System.out.println("Digite quanto você quer depositar: ");
                    depositValue = input.nextDouble();

                    // Verifica se o valor é negativo
                    if(depositValue <= 0) {
                        System.out.println("Não é possível depositar um valor negativo ou zerado na sua conta. Tente novamente.");
                    }

                }

                // adiciona esse valor a conta
                accountBalance += depositValue;

                System.out.println("\n Saldo atualizado: R$ " + accountBalance);
            } else if (choice == 3) {
                double withDrawal = 0;



                // Solicita o valor para transferir
                while (withDrawal > accountBalance || withDrawal <= 0) {
                    System.out.println("Quanto você quer transferir: ");
                    withDrawal = input.nextDouble();

                    if(withDrawal > accountBalance) {
                        System.out.println("Saldo insuficiente para realizar essa operação.");
                    }

                    if(withDrawal <= 0) {
                        System.out.println("Não é possível transferir um valor negativo ou zerado.");
                    }

                }

                // Retira o valor transferido da conta
                accountBalance -= withDrawal;

                // Retorna o valor do saldo atualizado
                System.out.println("Saldo atualizado: R$ " + accountBalance);


            } else {
                System.out.println("Opção inválida. Tente novamente");
            }


        }


    }
}