package aula05;

public class Main {
    public static void main(String[] args) {

        // HERANÇA
        ClinicoGeral c1 = new ClinicoGeral(true, true);
        c1.tratarPaciente();
        c1.receitar();

        Cirurgiao c2 = new Cirurgiao(true);
        c2.tratarPaciente();
        c2.fazerIncisao();

        // RELACIONAMENTO
        Cliente cliente = new Cliente("João");
        Vendedor vendedor = new Vendedor("Maria");

        Pedido pedido1 = new Pedido(1, cliente, vendedor);

        cliente.adicionarPedido(pedido1);
        vendedor.emitirPedido(pedido1);

        System.out.println("Sistema executado com sucesso!");
    }
}