package aula01.Q04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Salario salarioFuncionario = new Salario();

        System.out.print("Digite o salário bruto: ");
        salarioFuncionario.salarioBruto = sc.nextDouble();

        System.out.println(salarioFuncionario.mostrarResultado());
        sc.close();
    }
}
