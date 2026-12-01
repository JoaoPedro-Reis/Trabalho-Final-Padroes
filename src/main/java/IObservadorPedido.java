/** Observer: quem quer ser avisado quando o estado de um pedido muda. */
public interface IObservadorPedido {

    void atualizar(Pedido pedido);
}