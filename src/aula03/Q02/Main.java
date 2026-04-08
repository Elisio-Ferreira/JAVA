package aula03.Q02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Aluno a = new Aluno();

        System.out.print("Digite o nome do aluno: ");
        a.nome = sc.nextLine();

        System.out.print("Digite a primeira nota: ");
        a.n1 = sc.nextDouble();

        System.out.print("Digite a segunda nota: ");
        a.n2 = sc.nextDouble();

        System.out.println("\nAluno: " + a.nome);
        System.out.println("Média: " + a.calcularMedia());
        System.out.println("Situação: " + a.verificarSituacao());

        sc.close();
    }
}