import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class StrategyTest {

    @Test
    public void deveCalcularValorDeCadaFormaDePagamento() {
        BigDecimal valor = new BigDecimal("100.00");

        assertEquals(new BigDecimal("100.00"), new PagamentoDebito().calcular(valor, 1));
        assertEquals(new BigDecimal("95.00"), new PagamentoDinheiroPix().calcular(valor, 1));
        assertEquals(new BigDecimal("100.00"), new PagamentoCredito().calcular(valor, 1));
        assertEquals(new BigDecimal("106.00"), new PagamentoCredito().calcular(valor, 3));
    }

    @Test
    public void devePagarPedidoTrocandoAEstrategia() {
        Pedido pedido = new PedidoRetirada();
        pedido.adicionarItem(new Item("Combo", new BigDecimal("100.00")));

        pedido.pagar(new PagamentoDinheiroPix());
        assertEquals(new BigDecimal("95.00"), pedido.getTotalPago());

        pedido.pagar(new PagamentoCredito(), 2);
        assertEquals(new BigDecimal("104.00"), pedido.getTotalPago());
    }

    @Test
    public void naoDeveParcelarEmZeroVezes() {
        assertThrows(IllegalArgumentException.class,
                () -> new PagamentoCredito().calcular(new BigDecimal("100.00"), 0));
    }
}
