package aula04.lista_Exercicio.Ex_04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Filme filme = null;
        int opcao;

        do {
            System.out.println("\n--- STREAMING ---");
            System.out.println("1 - Cadastrar título");
            System.out.println("2 - Exibir detalhes");
            System.out.println("3 - Avaliar");
            System.out.println("4 - Média de avaliações");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Gênero: ");
                    String genero = sc.nextLine();

                    System.out.print("Ano: ");
                    int ano = sc.nextInt();

                    System.out.print("Duração (min): ");
                    int duracao = sc.nextInt();

                    filme = new Filme(nome, genero, ano, duracao);
                    System.out.println("Filme cadastrado!");
                    break;

                case 2:
                    if (filme != null) {
                        filme.exibirDetalhes();
                    } else {
                        System.out.println("Nenhum filme cadastrado!");
                    }
                    break;

                case 3:
                    if (filme != null) {
                        System.out.print("Digite a nota (0 a 10): ");
                        int nota = sc.nextInt();
                        filme.avaliar(nota);
                    } else {
                        System.out.println("Nenhum filme cadastrado!");
                    }
                    break;

                case 4:
                    if (filme != null) {
                        System.out.println("Média das avaliações: " + filme.calcularMediaAvaliacoes());
                    } else {
                        System.out.println("Nenhum filme cadastrado!");
                    }
                    break;

                case 5:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);

        sc.close();
    }
}