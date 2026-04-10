package aula04.lista_Exercicio.Ex_01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char opcao;

        do {
            Funcionario f = new Funcionario();

            System.out.print("Digite a matricula: ");
            f.setMatricula(sc.nextInt());
            sc.nextLine();

            System.out.print("Digite o nome: ");
            f.setNome(sc.nextLine());

            System.out.print("Digite o salario bruto: ");
            f.setSalarioBruto(sc.nextDouble());

            f.exibirContracheque();

            System.out.print("\nDeseja cadastrar outro funcionario? (s/n): ");
            opcao = sc.next().charAt(0);

        } while (opcao == 's' || opcao == 'S');

        System.out.println("Programa encerrado.");
        sc.close();
    }
}
