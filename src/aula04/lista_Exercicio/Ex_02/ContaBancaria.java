package aula04.lista_Exercicio.Ex_02;

public class ContaBancaria {


    private int numeroConta;
    private String titular;
    private double saldo;


    public ContaBancaria(int numeroConta, String titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0.0;
    }


    public void consultarSaldo() {
        System.out.println("Saldo atual: R$ " + saldo);
    }


    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado!");
        } else {
            System.out.println("Valor inválido!");
        }
    }


    public void sacar(double valor) {
        if (saldo > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado!");
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }


    public void transferir(ContaBancaria destino, double valor) {
        if (saldo > 0 && valor <= saldo) {
            saldo -= valor;
            destino.saldo += valor;
            System.out.println("Transferência realizada!");
        } else {
            System.out.println("Saldo insuficiente para transferir!");
        }
    }
}