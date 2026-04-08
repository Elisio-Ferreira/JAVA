package aula04.lista_Exercicio.Ex_01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char opcao;

        do {

            System.out.print("Digite a matrícula: ");
            int matricula = sc.nextInt();
            sc.nextLine();

            System.out.print("Digite o nome: ");
            String nome = sc.nextLine();

            System.out.print("Digite o salário bruto: ");
            double salarioBruto = sc.nextDouble();


            Funcionario f = new Funcionario(matricula, nome, salarioBruto);


            f.exibirContracheque();


            System.out.print("\nDeseja cadastrar outro funcionário? (s/n): ");
            opcao = sc.next().charAt(0);

        } while (opcao == 's' || opcao == 'S');

        System.out.println("Programa encerrado.");
        sc.close();
    }
}