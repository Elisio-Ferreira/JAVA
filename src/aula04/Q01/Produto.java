package aula04.Q01;

public class Produto {

    int codigo;
    String nome;
    String tamanhoPeso;
    String cor;
    double valor;
    int quantidade;

    public Produto(int codigo, String nome, String tamanhoPeso, String cor, double valor, int quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.tamanhoPeso = tamanhoPeso;
        this.cor = cor;
        this.valor = valor;
        this.quantidade = quantidade;
    }

    public void vender(int qtd) {
        if (qtd <= quantidade) {
            quantidade -= qtd;
            System.out.println("Venda realizada!");
        } else {
            System.out.println("Estoque insuficiente!");
        }
    }

    public double calcularTotal(int qtd) {
        return qtd * valor;
    }

    public double aplicarPagamento(double total, int formaPagamento) {
        if (formaPagamento >= 1 && formaPagamento <= 4) {
            return total * 0.95;
        }

        return total;
    }

    public double calcularTroco(double total, double valorPago) {
        if (valorPago > total) {
            return valorPago - total;
        }

        return 0;
    }

    public double calcularParcela(double total) {
        return total / 3;
    }

    public void mostrar() {
        System.out.println("\nProduto: " + nome);
        System.out.println("Estoque: " + quantidade);
    }
}
