/** State: o entregador saiu com o pedido. Já não pode ser cancelado. */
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