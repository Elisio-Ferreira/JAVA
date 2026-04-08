package aula01.Q01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

       Clt funcionario = new Clt();

//   ===== IMPORTANDO O TECLADO =====
        Scanner sc = new Scanner(System.in);

//   ===== ENTRADA DE VALORES =====
        funcionario.valorHora = 15.00;
        funcionario.horasTrabalhadas = 40;


//   ===== PRINTANDO NA TELA OS VALORES ======
        System.out.println("Salário do funcionário: R$ " + funcionario.calcularSalario());
    }
}
