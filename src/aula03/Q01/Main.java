package aula03.Q01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Funcionario f = new Funcionario();

        System.out.print("Digite a matrícula: ");
        f.matricula = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite o nome: ");
        f.nome = sc.nextLine();

        System.out.print("Digite o salário bruto: ");
        f.salarioBruto = sc.nextDouble();

        f.exibirContracheque();

        sc.close();
    }
}
