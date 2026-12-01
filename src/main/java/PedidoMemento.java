import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Memento: foto imutável do que pode ser editado no pedido (os itens).
 * Só o Pedido deve ler o conteúdo; quem guarda o memento (HistoricoPedido) não mexe nele.
 */
public class PedidoMemento {

    private final List<ComponenteCardapio> itens;

    PedidoMemento(List<ComponenteCardapio> itens) {
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
    }

    List<ComponenteCardapio> getItens() {
        return itens;
    }
}