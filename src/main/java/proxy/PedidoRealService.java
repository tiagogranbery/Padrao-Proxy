package proxy;

public class PedidoRealService implements PedidoService {

    @Override
    public void realizarPedido(String cliente, String hamburguer) {

        System.out.println(
                "Pedido realizado para " + cliente
                        + ": " + hamburguer
        );
    }
}