import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class TemplateMethodTest {

    @Test
    public void deveCobrarTaxaDeEntregaNoTotal() {
        Pedido pedido = new PedidoEntrega();
        pedido.adicionarItem(new Hamburguer());
        pedido.setDistanciaKm(3); // taxa: 5.00 + 3 * 2.00

        assertEquals(new BigDecimal("11.00"), pedido.calcularTaxaEntrega());
        assertEquals(new BigDecimal("29.90"), pedido.calcularTotal());
    }

    @Test
    public void naoDeveCobrarTaxaNaRetirada() {
        Pedido pedido = new PedidoRetirada();
        pedido.adicionarItem(new Hamburguer());
        pedido.setDistanciaKm(3);

        assertEquals(BigDecimal.ZERO, pedido.calcularTaxaEntrega());
        assertEquals(new BigDecimal("18.90"), pedido.calcularTotal());
    }
}
