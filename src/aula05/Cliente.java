package aula05;

import java.util.ArrayList;

public class Cliente {

    private String nome;
    private ArrayList<Pedido> pedidos;

    public Cliente(String nome) {
        this.nome = nome;
        this.pedidos = new ArrayList<>();
    }

    public void adicionarPedido(Pedido p) {
        pedidos.add(p);
    }
}