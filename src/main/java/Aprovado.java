/** State: pedido recém-criado e aprovado. É o único estado em que ainda se pode editar. */
public class Aprovado extends EstadoPedido {

    @Override
    public String getNome() {
        return "Aprovado";
    }

    @Override
    public boolean podeEditar() {
        return true;
    }

    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new Preparando());
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.setEstado(new Cancelado());
    }
}