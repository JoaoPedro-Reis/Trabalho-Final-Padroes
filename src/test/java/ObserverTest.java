import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ObserverTest {

    @Test
    public void deveAvisarClienteACadaMudancaDeEstado() {
        Pedido pedido = new PedidoEntrega();
        pedido.setNumero(7);
        pedido.setNomeCliente("Ana");
        ClienteObserver cliente = new ClienteObserver();
        pedido.adicionarObservador(cliente);

        pedido.avancar();
        pedido.avancar();

        assertEquals(2, cliente.getMensagens().size());
        assertEquals("Olá, Ana! Seu pedido #7 agora está: Preparando", cliente.getMensagens().get(0));
    }

    @Test
    public void deveAvisarCozinhaSomenteDoCancelamento() {
        Pedido pedido = new PedidoEntrega();
        pedido.setNumero(7);
        CozinhaObserver cozinha = new CozinhaObserver();
        pedido.adicionarObservador(cozinha);

        pedido.avancar();
        assertEquals(0, cozinha.getMensagens().size());

        pedido.cancelar();
        assertEquals(1, cozinha.getMensagens().size());
    }

    @Test
    public void deveAvisarVariosObservadoresAoMesmoTempo() {
        Pedido pedido = new PedidoEntrega();
        ClienteObserver cliente = new ClienteObserver();
        CozinhaObserver cozinha = new CozinhaObserver();
        pedido.adicionarObservador(cliente);
        pedido.adicionarObservador(cozinha);

        pedido.cancelar();

        assertEquals(1, cliente.getMensagens().size());
        assertEquals(1, cozinha.getMensagens().size());
    }
}
