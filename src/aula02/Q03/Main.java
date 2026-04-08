package aula02.Q03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double soma = 0;
        int quantidade = 0;
        String resposta;

        do {
            System.out.print("Digite uma nota: ");
            double nota = scanner.nextDouble();

            soma += nota;
            quantidade++;

            while (true) {
                System.out.print("Deseja continuar? (S/N): ");
                resposta = scanner.next();

                if (resposta.equalsIgnoreCase("S") || resposta.equalsIgnoreCase("N")) {
                    break;
                }

                System.out.println("Opção inválida! Tente novamente.");
            }

        } while (resposta.equalsIgnoreCase("S"));

        double media = soma / quantidade;

        System.out.println("Média das notas: " + media);
        scanner.close();
        System.out.println("Obrigado por usar nosso programa!");
    }
}
