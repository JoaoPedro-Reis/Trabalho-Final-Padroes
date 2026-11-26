import java.math.BigDecimal;

/** Factory Method: as subclasses decidem qual tipo de Pedido criar. */
public abstract class CriadorPedido {

    public Pedido novoPedido(String nomeCliente, BigDecimal valorLanche, double distanciaKm) {
        Pedido pedido = criarPedido();
        pedido.setNumero(CentralPedidos.getInstance().proximoNumero());
        pedido.setNomeCliente(nomeCliente);
        pedido.setValorLanche(valorLanche);
        pedido.setDistanciaKm(distanciaKm);
        CentralPedidos.getInstance().registrar(pedido);
        return pedido;
    }

    protected abstract Pedido criarPedido();
}