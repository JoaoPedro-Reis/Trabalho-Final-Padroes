/** State: estado final. O pedido foi entregue (ou retirado) e nada mais pode mudar. */
public class Entregue extends EstadoPedido {

    @Override
    public String getNome() {
        return "Entregue";
    }
}