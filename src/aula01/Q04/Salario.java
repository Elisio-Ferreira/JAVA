package aula01.Q04;

public class Salario {
    double salarioBruto;

    public double calcularDesconto() {
        if (salarioBruto <= 900) {
            return 0;
        }

        if (salarioBruto <= 1500) {
            return salarioBruto * 0.05;
        }

        if (salarioBruto <= 2500) {
            return salarioBruto * 0.10;
        }

        return salarioBruto * 0.20;
    }

    public String mostrarFaixaDesconto() {
        if (salarioBruto <= 900) {
            return "Isento de IR";
        }

        if (salarioBruto <= 1500) {
            return "Desconto de 5%";
        }

        if (salarioBruto <= 2500) {
            return "Desconto de 10%";
        }

        return "Desconto de 20%";
    }

    public double calcularSalarioLiquido() {
        return salarioBruto - calcularDesconto();
    }

    public String mostrarResultado() {
        return mostrarFaixaDesconto()
                + "\nSalário bruto: R$ " + salarioBruto
                + "\nDesconto: R$ " + calcularDesconto()
                + "\nSalário líquido: R$ " + calcularSalarioLiquido();
    }
}
