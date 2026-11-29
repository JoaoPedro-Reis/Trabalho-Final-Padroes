import java.util.ArrayList;
import java.util.List;

/**
 * Builder: monta um Pedido passo a passo (cliente, itens, distância, observação),
 * valida no build() e entrega os dados ao CriadorPedido (Factory Method),
 * que decide se o pedido é de entrega ou de retirada.
 */
public class PedidoBuilder {

    private final CriadorPedido criador;
    private String nomeCliente;
    private final List<ComponenteCardapio> itens = new ArrayList<>();
    private double distanciaKm;
    private String observacao;

    public PedidoBuilder(CriadorPedido criador) {
        if (criador == null) {
            throw new IllegalArgumentException("Criador nulo");
        }
        this.criador = criador;
    }

    public static PedidoBuilder paraEntrega() {
        return new PedidoBuilder(new CriadorPedidoEntrega());
    }

    public static PedidoBuilder paraRetirada() {
        return new PedidoBuilder(new CriadorPedidoRetirada());
    }

    public PedidoBuilder cliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
        return this;
    }

    public PedidoBuilder item(ComponenteCardapio item) {
        if (item == null) {
            throw new IllegalArgumentException("Item nulo");
        }
        itens.add(item);
        return this;
    }

    public PedidoBuilder distanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
        return this;
    }

    public PedidoBuilder observacao(String observacao) {
        this.observacao = observacao;
        return this;
    }

    public Pedido build() {
        if (nomeCliente == null || nomeCliente.isBlank()) {
            throw new IllegalStateException("O pedido precisa de um cliente");
        }
        if (itens.isEmpty()) {
            throw new IllegalStateException("O pedido precisa de pelo menos um item");
        }
        return criador.novoPedido(nomeCliente, new ArrayList<>(itens), distanciaKm, observacao);
    }
}