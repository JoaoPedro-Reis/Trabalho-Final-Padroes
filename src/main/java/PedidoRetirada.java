import java.math.BigDecimal;

public class PedidoRetirada extends Pedido {

    @Override
    public BigDecimal calcularTaxaEntrega() {
        return BigDecimal.ZERO;
    }

    @Override
    public boolean isEntrega() {
        return false;
    }

    @Override
    public String getTipo() {
        return "PedidoRetirada";
    }
}