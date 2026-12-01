import java.math.BigDecimal;

/**
 * Decorator: embrulha um Lanche e acrescenta nome e preço de um adicional.
 * Como também é um Lanche, os decorators podem ser empilhados:
 * new Salada(new Bacon(new Hamburguer())).
 */
public abstract class AdicionalDecorator extends Lanche {

    protected final Lanche lanche;

    protected AdicionalDecorator(Lanche lanche) {
        if (lanche == null) {
            throw new IllegalArgumentException("Lanche nulo");
        }
        this.lanche = lanche;
    }

    protected abstract String getNomeAdicional();

    protected abstract BigDecimal getPrecoAdicional();

    @Override
    public String getNome() {
        return lanche.getNome();
    }

    @Override
    public BigDecimal getPreco() {
        return lanche.getPreco().add(getPrecoAdicional());
    }

    @Override
    public String getDescricao() {
        return lanche.getDescricao() + " + " + getNomeAdicional();
    }
}