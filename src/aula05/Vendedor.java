package aula05;

import java.util.ArrayList;

public class Vendedor {

    private String nome;
    private ArrayList<Pedido> pedidos;

    public Vendedor(String nome) {
        this.nome = nome;
        this.pedidos = new ArrayList<>();
    }

    public void emitirPedido(Pedido p) {
        pedidos.add(p);
    }
}