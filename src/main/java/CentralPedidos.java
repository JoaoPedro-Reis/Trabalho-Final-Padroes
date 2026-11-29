import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Singleton: ponto único de registro e numeração dos pedidos. */
public class CentralPedidos {

    private static CentralPedidos instancia;

    private final List<Pedido> pedidos = new ArrayList<>();
    private int ultimoNumero = 0;

    private CentralPedidos() {
    }

    public static synchronized CentralPedidos getInstance() {
        if (instancia == null) {
            instancia = new CentralPedidos();
        }
        return instancia;
    }

    public synchronized int proximoNumero() {
        ultimoNumero++;
        return ultimoNumero;
    }

    public synchronized void registrar(Pedido pedido) {
        pedidos.add(pedido);
    }

    /** Prototype em uso: clona um pedido anterior, numera a cópia e a registra. */
    public synchronized Pedido repetirPedido(Pedido original) {
        if (original == null) {
            throw new IllegalArgumentException("Pedido nulo");
        }
        Pedido copia = original.clonar();
        copia.setNumero(proximoNumero());
        registrar(copia);
        return copia;
    }

    public synchronized List<Pedido> getPedidos() {
        return Collections.unmodifiableList(new ArrayList<>(pedidos));
    }

    /** Zera a central (útil para isolar os testes com @BeforeEach). */
    public synchronized void limpar() {
        pedidos.clear();
        ultimoNumero = 0;
    }
}