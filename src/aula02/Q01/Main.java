package aula02.Q01;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String resposta;

        do {
            // ==== Aqui esta sendo a emtrada de dados ===
            System.out.print("Digite seu nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite sua idade: ");
            int idade = scanner.nextInt();
            scanner.nextLine();

            // ===== Aqui estou exibindo dados =====
            System.out.println("Nome: " + nome);
            System.out.println("Idade: " + idade);

            // ====== Aqui estou perguntando se deseja repetir ======
            System.out.print("Deseja cadastrar outra pessoa? (sim/nao): ");
            resposta = scanner.nextLine();

        } while (resposta.equalsIgnoreCase("sim"));

        System.out.println("Programa encerrado.");

        scanner.close();
    }
}