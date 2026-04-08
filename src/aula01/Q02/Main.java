package aula01.Q02;

public class Main {
    public static void main(String[] args) {
        Comparador comparador = new Comparador();

        // estou colocando o valor 100 e 20 dentro do atributo valor1 e valor2 do objeto comparador.
        comparador.valor1 = 100;
        comparador.valor2 = 20;

        System.out.println(comparador.comparar());
    }
}
