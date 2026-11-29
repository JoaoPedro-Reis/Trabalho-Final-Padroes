import java.math.BigDecimal;

/**
 * Decorator: componente concreto. É o lanche base (pão, carne e queijo),
 * que pode ser decorado com adicionais.
 */
public class Hamburguer extends Lanche {

    private static final BigDecimal PRECO_BASE = new BigDecimal("18.90");

    @Override
    public String getNome() {
        return "Hambúrguer";
    }

    @Override
    public BigDecimal getPreco() {
        return PRECO_BASE;
    }

    @Override
    public String getDescricao() {
        return getNome() + " (pão, carne, queijo)";
    }
}