package proxy;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" PROXY - HAMBURGUERIA ");
        System.out.println("==================================");

        PedidoService pedidoService =
                new PedidoProxy();

        pedidoService.realizarPedido(
                "Tiago",
                "X-Bacon"
        );

        pedidoService.realizarPedido(
                "",
                "Hambúrguer Artesanal"
        );

        System.out.println("\n==================================");
        System.out.println(" Processo finalizado!");
        System.out.println("==================================");
    }
}