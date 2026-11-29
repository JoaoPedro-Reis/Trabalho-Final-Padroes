/**
 * State: cada estado do pedido decide o que pode acontecer a partir dele.
 * Por padrão nada é permitido; cada estado concreto sobrescreve só o que aceita.
 */
public abstract class EstadoPedido {

    public abstract String getNome();

    /** Só o estado inicial permite editar o pedido (itens, observação, desfazer). */
    public boolean podeEditar() {
        return false;
    }

    public void avancar(Pedido pedido) {
        throw new IllegalStateException("Pedido " + getNome() + " não pode avançar");
    }

    public void cancelar(Pedido pedido) {
        throw new IllegalStateException("Pedido " + getNome() + " não pode ser cancelado");
    }
}