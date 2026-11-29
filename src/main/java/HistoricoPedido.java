import java.util.ArrayDeque;
import java.util.Deque;

/** Memento: . guarda os mementos em uma pilha, o último salvo é o primeiro a voltar. */
public class HistoricoPedido {

    private final Deque<PedidoMemento> pilha = new ArrayDeque<>();

    public void guardar(PedidoMemento memento) {
        pilha.push(memento);
    }

    public PedidoMemento desfazer() {
        if (pilha.isEmpty()) {
            throw new IllegalStateException("Não há nada para desfazer");
        }
        return pilha.pop();
    }

    public boolean isVazio() {
        return pilha.isEmpty();
    }
}