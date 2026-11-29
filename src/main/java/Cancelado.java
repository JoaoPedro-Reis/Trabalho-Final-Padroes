/** State: estado final. O pedido foi cancelado e nada mais pode mudar. */
public class Cancelado extends EstadoPedido {

    @Override
    public String getNome() {
        return "Cancelado";
    }
}