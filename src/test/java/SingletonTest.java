import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SingletonTest {

    @BeforeEach
    public void limparCentral() {
        CentralPedidos.getInstance().limpar();
    }

    @Test
    public void deveRetornarSempreAMesmaInstancia() {
        assertSame(CentralPedidos.getInstance(), CentralPedidos.getInstance());
    }

    @Test
    public void deveNumerarEGuardarOsPedidosNaMesmaCentral() {
        PedidoBuilder.paraEntrega().cliente("Ana").item(new Hamburguer()).build();
        PedidoBuilder.paraRetirada().cliente("Bia").item(new Hamburguer()).build();

        assertEquals(2, CentralPedidos.getInstance().getPedidos().size());
        assertEquals(1, CentralPedidos.getInstance().getPedidos().get(0).getNumero());
        assertEquals(2, CentralPedidos.getInstance().getPedidos().get(1).getNumero());
    }
}
