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
                    Saldo inicial: R$ %.2f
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
                // Receber valor
                System.out.println("Receber valor (Depósito)");
            } else if (choice == 3) {
                // Enviar valor
                System.out.println("Transferir valor (Saque)");
            } else {
                System.out.println("Opção inválida. Tente novamente");
            }


        }


    }
}