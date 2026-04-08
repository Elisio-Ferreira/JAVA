package aula04.lista_Exercicio.Ex_02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        ContaBancaria conta1 = new ContaBancaria(1, "Elisio");
        ContaBancaria conta2 = new ContaBancaria(2, "Fernanda");

        int opcao;

        do {
            System.out.println("\n--- MENU BANCÁRIO ---");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    conta1.consultarSaldo();
                    break;

                case 2:
                    System.out.print("Digite o valor: ");
                    double deposito = sc.nextDouble();
                    conta1.depositar(deposito);
                    break;

                case 3:
                    System.out.print("Digite o valor: ");
                    double saque = sc.nextDouble();
                    conta1.sacar(saque);
                    break;

                case 4:
                    System.out.print("Digite o valor: ");
                    double valor = sc.nextDouble();
                    conta1.transferir(conta2, valor);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}