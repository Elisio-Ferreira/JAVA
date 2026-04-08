package aula02.Q02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a matrícula: ");
        int matricula = scanner.nextInt();
        scanner.nextLine(); // limpar buffer

        System.out.print("Digite o nome completo: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o salário bruto: ");
        double salarioBruto = scanner.nextDouble();

        // Cálculos
        double inss = salarioBruto * 0.15;
        double salarioLiquido = salarioBruto - inss;

        // Saída (contracheque)
        System.out.println("\n--- CONTRACHEQUE ---");
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome completo: " + nome);
        System.out.println("Salário Bruto: R$ " + salarioBruto);
        System.out.println("Dedução INSS: R$ " + inss);
        System.out.println("Salário Líquido: R$ " + salarioLiquido);

        scanner.close();
    }
}