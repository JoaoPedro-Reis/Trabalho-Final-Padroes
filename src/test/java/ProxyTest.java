import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProxyTest {

    @Test
    public void deveCarregarCardapioSoQuandoForUsado() {
        CardapioProxy cardapio = new CardapioProxy();
        assertFalse(cardapio.isCarregado());

        cardapio.getRaiz();

        assertTrue(cardapio.isCarregado());
    }

    @Test
    public void deveReutilizarCardapioJaCarregado() {
        CardapioProxy cardapio = new CardapioProxy();

        assertSame(cardapio.getRaiz(), cardapio.getRaiz());
    }

    @Test
    public void deveBuscarItemNoCardapioReal() {
        IConsultaCardapio cardapio = new CardapioProxy();

        assertTrue(cardapio.buscarPorNome("suco").isPresent());
        assertFalse(cardapio.buscarPorNome("Pizza").isPresent());
    }
}
