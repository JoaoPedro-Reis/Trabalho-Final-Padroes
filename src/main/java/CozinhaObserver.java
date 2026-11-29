import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Observer: a cozinha só precisa saber quando um pedido é cancelado, para parar o preparo. */
public class CozinhaObserver implements ObservadorPedido {

    private final List<String> mensagens = new ArrayList<>();

    @Override
    public void atualizar(Pedido pedido) {
        if (pedido.getEstado() instanceof Cancelado) {
            mensagens.add("Cozinha: pedido #" + pedido.getNumero() + " foi cancelado, parar o preparo");
        }
    }

    public List<String> getMensagens() {
        return Collections.unmodifiableList(mensagens);
    }
}