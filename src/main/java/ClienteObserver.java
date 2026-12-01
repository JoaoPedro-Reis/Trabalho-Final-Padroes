import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Observer: o cliente é avisado de toda mudança de estado do seu pedido. */
public class ClienteObserver implements IObservadorPedido {

    private final List<String> mensagens = new ArrayList<>();

    @Override
    public void atualizar(Pedido pedido) {
        mensagens.add("Olá, " + pedido.getNomeCliente() + "! Seu pedido #" + pedido.getNumero()
                + " agora está: " + pedido.getEstado().getNome());
    }

    public List<String> getMensagens() {
        return Collections.unmodifiableList(mensagens);
    }
}