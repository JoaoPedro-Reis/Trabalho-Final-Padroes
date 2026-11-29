import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Memento:
 * Só o Pedido deve ler o conteúdo; quem guarda o memento (HistoricoPedido) não mexe nele.
 */
public class PedidoMemento {

    private final List<ComponenteCardapio> itens;
    private final String observacao;

    PedidoMemento(List<ComponenteCardapio> itens, String observacao) {
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
        this.observacao = observacao;
    }

    List<ComponenteCardapio> getItens() {
        return itens;
    }

    String getObservacao() {
        return observacao;
    }
}