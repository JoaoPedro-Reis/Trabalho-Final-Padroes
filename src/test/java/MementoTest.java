import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class MementoTest {

    @Test
    public void deveDesfazerAsEdicoesNaOrdemInversa() {
        Pedido pedido = new PedidoRetirada();
        pedido.adicionarItem(new Hamburguer());
        pedido.salvarEstado();
        pedido.adicionarItem(new Item("Suco", new BigDecimal("8.00")));
        pedido.salvarEstado();
        pedido.adicionarItem(new Item("Refrigerante", new BigDecimal("6.00")));

        pedido.desfazer();
        assertEquals(2, pedido.getItens().size());

        pedido.desfazer();
        assertEquals(1, pedido.getItens().size());
    }

    @Test
    public void naoDeveDesfazerSemHistoricoOuDepoisDeAprovado() {
        Pedido semHistorico = new PedidoRetirada();
        assertThrows(IllegalStateException.class, () -> semHistorico.desfazer());

        Pedido aprovado = new PedidoRetirada();
        aprovado.salvarEstado();
        aprovado.avancar();
        assertThrows(IllegalStateException.class, () -> aprovado.desfazer());
    }
}
