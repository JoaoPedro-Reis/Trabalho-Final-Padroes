/** Observer: quem quer ser avisado quando o estado de um pedido muda. */
public interface ObservadorPedido {

    void atualizar(Pedido pedido);
}