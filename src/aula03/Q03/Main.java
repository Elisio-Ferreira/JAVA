package aula03.Q03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        int opcao;

        do {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Divisão");
            System.out.println("4 - Multiplicação");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();

            if (opcao >= 1 && opcao <= 4) {
                System.out.print("Digite o primeiro número: ");
                double n1 = sc.nextDouble();

                System.out.print("Digite o segundo número: ");
                double n2 = sc.nextDouble();

                switch (opcao) {
                    case 1:
                        System.out.println("Resultado: " + calc.somar(n1, n2));
                        break;
                    case 2:
                        System.out.println("Resultado: " + calc.subtrair(n1, n2));
                        break;
                    case 3:
                        System.out.println("Resultado: " + calc.dividir(n1, n2));
                        break;
                    case 4:
                        System.out.println("Resultado: " + calc.multiplicar(n1, n2));
                        break;
                }
            } else if (opcao != 0) {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        System.out.println("Encerrado!");
        sc.close();
    }
}