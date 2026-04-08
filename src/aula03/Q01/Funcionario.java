package aula03.Q01;

class Funcionario {
    int matricula;
    String nome;
    double salarioBruto;

    double calcularINSS() {
        return salarioBruto * 0.15;
    }

    double calcularSalarioLiquido() {
        return salarioBruto - calcularINSS();
    }

    void exibirContracheque() {
        System.out.println("\n----- CONTRACHEQUE -----");
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome completo: " + nome);
        System.out.println("Salário Bruto: R$ " + salarioBruto);
        System.out.println("Dedução INSS: R$ " + calcularINSS());
        System.out.println("Salário Líquido: R$ " + calcularSalarioLiquido());
    }
}
