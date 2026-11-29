import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Observer: o entregador só precisa saber quando um pedido de entrega fica pronto. */
public class EntregadorObserver implements ObservadorPedido {

    private final List<String> mensagens = new ArrayList<>();

    @Override
    public void atualizar(Pedido pedido) {
        if (pedido.getEstado() instanceof Pronto && pedido.isEntrega()) {
            mensagens.add("Entregador: pedido #" + pedido.getNumero() + " está pronto para entrega ("
                    + pedido.getDistanciaKm() + " km)");
        }
    }

    public List<String> getMensagens() {
        return Collections.unmodifiableList(mensagens);
    }
}