package aula01.Q02;

public class Comparador {
    int valor1;
    int valor2;

    public String comparar() {
        if (valor1 > valor2) {
            return "O primeiro valor é MAIOR que o segundo.";
        }

        if (valor1 < valor2) {
            return "O primeiro valor é MENOR que o segundo.";
        }

        return "Os dois valores são IGUAIS.";
    }
}
