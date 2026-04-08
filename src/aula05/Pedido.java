package aula05;

public class Pedido {

    private int numero;
    private Cliente cliente;
    private Vendedor vendedor;

    public Pedido(int numero, Cliente cliente, Vendedor vendedor) {
        this.numero = numero;
        this.cliente = cliente;
        this.vendedor = vendedor;
    }
}