package aula04.lista_Exercicio.Ex_01;

public class Funcionario {

    private int matricula;
    private String nome;
    private double salarioBruto;

    public Funcionario() {
    }

    public Funcionario(int matricula, String nome, double salarioBruto) {
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBruto = salarioBruto;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalarioBruto() {
        return salarioBruto;
    }

    public void setSalarioBruto(double salarioBruto) {
        this.salarioBruto = salarioBruto;
    }

    public double calcularInss() {
        return salarioBruto * 0.15;
    }

    public double calcularSalarioLiquido() {
        return salarioBruto - calcularInss();
    }

    public void exibirContracheque() {
        System.out.println("\n----- CONTRACHEQUE -----");
        System.out.println("Matricula: " + getMatricula());
        System.out.println("Nome: " + getNome());
        System.out.println("Salario Bruto: R$ " + getSalarioBruto());
        System.out.println("Desconto INSS (15%): R$ " + calcularInss());
        System.out.println("Salario Liquido: R$ " + calcularSalarioLiquido());
        System.out.println("------------------------");
    }
}
