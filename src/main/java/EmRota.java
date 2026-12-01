/** State: o entregador saiu com o pedido. */
public class EmRota extends EstadoPedido {

    @Override
    public String getNome() {
        return "Em rota";
    }

    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new Entregue());
    }
}