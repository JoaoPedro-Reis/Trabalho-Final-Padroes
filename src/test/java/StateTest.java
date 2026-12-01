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
    public void devePermitirCancelarSomenteAteFicarPronto() {
        Pedido preparando = new PedidoEntrega();
        preparando.avancar();
        preparando.cancelar();
        assertEquals("Cancelado", preparando.getEstado().getNome());

        Pedido emRota = new PedidoEntrega();
        emRota.avancar();
        emRota.avancar();
        emRota.avancar();
        assertThrows(IllegalStateException.class, () -> emRota.cancelar());
    }

    @Test
    public void naoDeveAvancarDeEstadoFinal() {
        Pedido cancelado = new PedidoEntrega();
        cancelado.cancelar();

        assertThrows(IllegalStateException.class, () -> cancelado.avancar());
    }

    @Test
    public void naoDeveEditarPedidoDepoisDeAprovado() {
        Pedido pedido = new PedidoEntrega();
        pedido.avancar();

        assertThrows(IllegalStateException.class, () -> pedido.adicionarItem(new Hamburguer()));
    }
}
