package proxy;

public class PedidoProxy implements PedidoService {

    private PedidoRealService pedidoRealService;

    public PedidoProxy() {

        this.pedidoRealService =
                new PedidoRealService();
    }

    @Override
    public void realizarPedido(String cliente, String hamburguer) {

        if (cliente == null || cliente.isBlank()) {

            System.out.println(
                    "Pedido bloqueado: cliente inválido."
            );

            return;
        }

        pedidoRealService.realizarPedido(
                cliente,
                hamburguer
        );
    }
}