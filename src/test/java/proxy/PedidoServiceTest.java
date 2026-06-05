package proxy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PedidoServiceTest {

    @Test
    void deveCriarServicoReal() {

        PedidoRealService service =
                new PedidoRealService();

        assertNotNull(service);
    }
}