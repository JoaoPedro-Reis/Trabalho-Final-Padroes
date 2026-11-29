/** State: a cozinha está preparando o pedido. */
public class Preparando extends EstadoPedido {

    @Override
    public String getNome() {
        return "Preparando";
    }

    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new Pronto());
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.setEstado(new Cancelado());
    }
}