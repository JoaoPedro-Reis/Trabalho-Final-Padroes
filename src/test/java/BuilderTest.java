import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class BuilderTest {

    @BeforeEach
    public void limparCentral() {
        CentralPedidos.getInstance().limpar();
    }

    @Test
    public void deveMontarPedidoPassoAPasso() {
        Pedido pedido = PedidoBuilder.paraEntrega()
                .cliente("Ana")
                .item(new Hamburguer())
                .item(new Item("Refrigerante", new BigDecimal("6.00")))
                .distanciaKm(3)
                .build();

        assertEquals("Ana", pedido.getNomeCliente());
        assertEquals(2, pedido.getItens().size());
        assertEquals(3.0, pedido.getDistanciaKm());
    }

    @Test
    public void naoDeveConstruirPedidoIncompleto() {
        PedidoBuilder semCliente = PedidoBuilder.paraEntrega().item(new Hamburguer());
        PedidoBuilder semItens = PedidoBuilder.paraEntrega().cliente("Ana");

        assertThrows(IllegalStateException.class, () -> semCliente.build());
        assertThrows(IllegalStateException.class, () -> semItens.build());
    }
}
