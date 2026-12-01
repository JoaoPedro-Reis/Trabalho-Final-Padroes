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
    public void deveAvisarVariosObservadoresAoMesmoTempo() {
        Pedido pedido = new PedidoEntrega();
        pedido.setNomeCliente("Ana");
        ClienteObserver cliente1 = new ClienteObserver();
        ClienteObserver cliente2 = new ClienteObserver();
        pedido.adicionarObservador(cliente1);
        pedido.adicionarObservador(cliente2);

        pedido.avancar();

        assertEquals(1, cliente1.getMensagens().size());
        assertEquals(1, cliente2.getMensagens().size());
    }
}
