/** State: pedido pronto. Se for entrega sai para a rota; se for retirada, o cliente busca. */
public class Pronto extends EstadoPedido {

    @Override
    public String getNome() {
        return "Pronto";
    }

    @Override
    public void avancar(Pedido pedido) {
        if (pedido.isEntrega()) {
            pedido.setEstado(new EmRota());
        } else {
            pedido.setEstado(new Entregue());
        }
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.setEstado(new Cancelado());
    }
}