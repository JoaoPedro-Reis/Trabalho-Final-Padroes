import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StateTest {

    @Test
    public void deveSeguirOFluxoDoPedidoDeEntrega() {
        Pedido pedido = new PedidoEntrega();
        assertEquals("Aprovado", pedido.getEstado().getNome());

        pedido.avancar();
        assertEquals("Preparando", pedido.getEstado().getNome());
        pedido.avancar();
        assertEquals("Pronto", pedido.getEstado().getNome());
        pedido.avancar();
        assertEquals("Em rota", pedido.getEstado().getNome());
        pedido.avancar();
        assertEquals("Entregue", pedido.getEstado().getNome());
    }

    @Test
    public void devePularEmRotaNoPedidoDeRetirada() {
        Pedido pedido = new PedidoRetirada();
        pedido.avancar();
        pedido.avancar();
        pedido.avancar();

        assertEquals("Entregue", pedido.getEstado().getNome());
    }


    @Test
    public void naoDeveAvancarDeEstadoFinal() {
        Pedido entregue = new PedidoRetirada();
        entregue.avancar();
        entregue.avancar();
        entregue.avancar(); // Aprovado -> Preparando -> Pronto -> Entregue

        assertThrows(IllegalStateException.class, () -> entregue.avancar());
    }

    @Test
    public void naoDeveEditarPedidoDepoisDeAprovado() {
        Pedido pedido = new PedidoEntrega();
        pedido.avancar();

        assertThrows(IllegalStateException.class, () -> pedido.adicionarItem(new Hamburguer()));
    }
}
