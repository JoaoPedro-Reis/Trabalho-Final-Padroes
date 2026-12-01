import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class PrototypeTest {

    @BeforeEach
    public void limparCentral() {
        CentralPedidos.getInstance().limpar();
    }

    @Test
    public void deveRepetirPedidoAnteriorSemAfetarOOriginal() {
        Pedido original = PedidoBuilder.paraEntrega()
                .cliente("Ana")
                .item(new Hamburguer())
                .distanciaKm(2)
                .build();

        Pedido copia = CentralPedidos.getInstance().repetirPedido(original);
        copia.adicionarItem(new Item("Suco", new BigDecimal("8.00")));

        assertNotSame(original, copia);
        assertEquals("PedidoEntrega", copia.getTipo());
        assertEquals("Ana", copia.getNomeCliente());
        assertEquals(1, original.getItens().size());
        assertEquals(2, copia.getItens().size());
    }

    @Test
    public void deveCriarCopiaComoPedidoNovo() {
        Pedido original = PedidoBuilder.paraRetirada().cliente("Bia").item(new Hamburguer()).build();
        original.pagar(new PagamentoDebito());
        original.avancar();

        Pedido copia = CentralPedidos.getInstance().repetirPedido(original);

        assertEquals(2, copia.getNumero());
        assertEquals("Aprovado", copia.getEstado().getNome());
        assertEquals(BigDecimal.ZERO, copia.getTotalPago());
    }
}
