package proxy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProxyTest {

    @Test
    void deveCriarProxy() {

        PedidoService proxy =
                new PedidoProxy();

        assertNotNull(proxy);
    }

    @Test
    void deveExecutarPedidoComClienteValido() {

        PedidoService proxy =
                new PedidoProxy();

        proxy.realizarPedido(
                "Tiago",
                "X-Bacon"
        );
    }

    @Test
    void deveBloquearPedidoComClienteInvalido() {

        PedidoService proxy =
                new PedidoProxy();

        proxy.realizarPedido(
                "",
                "X-Salada"
        );
    }
}