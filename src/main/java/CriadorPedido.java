import java.util.List;

/**
 * Factory Method: as subclasses decidem qual tipo(entrega ou retirada) de Pedido criar.
 * Quem monta os dados do pedido é o PedidoBuilder, que chama novoPedido() no final.
 */
public abstract class CriadorPedido {

    public Pedido novoPedido(String nomeCliente, List<ComponenteCardapio> itens,
                             double distanciaKm, String observacao) {
        Pedido pedido = criarPedido();
        pedido.setNumero(CentralPedidos.getInstance().proximoNumero());
        pedido.setNomeCliente(nomeCliente);
        for (ComponenteCardapio item : itens) {
            pedido.adicionarItem(item);
        }
        pedido.setDistanciaKm(distanciaKm);
        pedido.setObservacao(observacao);
        CentralPedidos.getInstance().registrar(pedido);
        return pedido;
    }

    protected abstract Pedido criarPedido();
}