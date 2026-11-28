import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

/**
 * Composite: componente comum a folhas (Item) e compostos (Categoria, Combo).
 * Também é a base do Decorator (AdicionalDecorator).
 */
public abstract class ComponenteCardapio {

    public abstract String getNome();

    public abstract BigDecimal getPreco();

    public String getDescricao() {
        return getNome();
    }

    public List<ComponenteCardapio> getFilhos() {
        return Collections.emptyList();
    }

    public void adicionar(ComponenteCardapio componente) {
        throw new UnsupportedOperationException("Este componente não aceita filhos");
    }

    public void remover(ComponenteCardapio componente) {
        throw new UnsupportedOperationException("Este componente não aceita filhos");
    }
}