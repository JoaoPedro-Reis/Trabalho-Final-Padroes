import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class CompositeTest {

    @Test
    public void deveSomarPrecoDeItensECategoriasAninhadas() {
        Categoria cardapio = new Categoria("Cardápio");
        Categoria bebidas = new Categoria("Bebidas");
        bebidas.adicionar(new Item("Suco", new BigDecimal("8.00")));
        bebidas.adicionar(new Item("Refrigerante", new BigDecimal("6.00")));
        cardapio.adicionar(bebidas);
        cardapio.adicionar(new Hamburguer());

        assertEquals(new BigDecimal("14.00"), bebidas.getPreco());
        assertEquals(new BigDecimal("32.90"), cardapio.getPreco());
    }

    @Test
    public void deveTratarItemECategoriaPeloMesmoTipo() {
        ComponenteCardapio folha = new Item("Suco", new BigDecimal("8.00"));
        ComponenteCardapio grupo = new Categoria("Bebidas");
        grupo.adicionar(folha);

        assertEquals(0, folha.getFilhos().size());
        assertEquals(1, grupo.getFilhos().size());
        assertThrows(UnsupportedOperationException.class, () -> folha.adicionar(grupo));
    }
}
