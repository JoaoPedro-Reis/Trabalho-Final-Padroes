import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class DecoratorTest {

    @Test
    public void deveAcrescentarPrecoEDescricaoDoAdicional() {
        Lanche lanche = new Bacon(new Hamburguer());

        assertEquals(new BigDecimal("22.40"), lanche.getPreco());
        assertEquals("Hambúrguer (pão, carne, queijo) + bacon", lanche.getDescricao());
    }

    @Test
    public void deveEmpilharVariosAdicionais() {
        Lanche lanche = new Salada(new Cebola(new Bacon(new Hamburguer())));

        assertEquals(new BigDecimal("25.90"), lanche.getPreco());
        assertEquals("Hambúrguer (pão, carne, queijo) + bacon + cebola + salada", lanche.getDescricao());
    }

    @Test
    public void deveSerUsadoComoItemDoPedido() {
        Pedido pedido = new PedidoRetirada();
        pedido.adicionarItem(new Bacon(new Hamburguer()));

        assertEquals(new BigDecimal("22.40"), pedido.calcularTotal());
    }
}
