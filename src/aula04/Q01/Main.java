package aula04.Q01;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Código do Produto:");
        int codigo = sc.nextInt();

        sc.nextLine();
        System.out.println("Nome do Produto:");
        String nome = sc.nextLine();

        System.out.println("Tamanho/Peso:");
        String tp = sc.nextLine();

        System.out.println("Cor:");
        String cor = sc.nextLine();

        System.out.println("Valor:");
        double valor = sc.nextDouble();

        System.out.println("Quantidade:");
        int qtd = sc.nextInt();


        Produto p = new Produto(codigo, nome, tp, cor, valor, qtd);

        System.out.println("\nQuantidade para compra:");
        int compra = sc.nextInt();

        double total = p.calcularTotal(compra);

        System.out.println("Forma de pagamento:");
        System.out.println("1-Pix 2-Espécie 3-Transferência 4-Débito 5-Crédito");
        int op = sc.nextInt();

        if (op >= 1 && op <= 4) {
            total = p.aplicarPagamento(total, op);
            System.out.println("Total com desconto: " + total);

            if (op == 2) {
                System.out.println("Valor pago:");
                double pago = sc.nextDouble();

                double troco = p.calcularTroco(total, pago);

                if (troco > 0) {
                    System.out.println("Troco: " + troco);
                }
            }

        } else if (op == 5) {
            System.out.println("3x de: " + p.calcularParcela(total));
        }

        p.vender(compra);
        p.mostrar();
    }
}
