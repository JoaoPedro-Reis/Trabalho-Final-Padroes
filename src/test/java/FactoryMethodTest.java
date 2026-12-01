import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FactoryMethodTest {

    @BeforeEach
    public void limparCentral() {
        CentralPedidos.getInstance().limpar();
    }

    @Test
    public void deveCriarPedidoDeEntrega() {
        CriadorPedido criador = new CriadorPedidoEntrega();

        Pedido pedido = criador.novoPedido("Ana", List.of(new Hamburguer()), 3);

        assertEquals("PedidoEntrega", pedido.getTipo());
        assertTrue(pedido.isEntrega());
    }

    @Test
    public void deveCriarPedidoDeRetirada() {
        CriadorPedido criador = new CriadorPedidoRetirada();

        Pedido pedido = criador.novoPedido("Bia", List.of(new Hamburguer()), 0);

        assertEquals("PedidoRetirada", pedido.getTipo());
        assertFalse(pedido.isEntrega());
    }
}
