import java.math.BigDecimal;
import java.math.RoundingMode;

public class PedidoEntrega extends Pedido {

    private static final BigDecimal TAXA_BASE = new BigDecimal("5.00");
    private static final BigDecimal VALOR_POR_KM = new BigDecimal("2.00");

    @Override
    public BigDecimal calcularTaxaEntrega() {
        BigDecimal porKm = VALOR_POR_KM.multiply(BigDecimal.valueOf(getDistanciaKm()));
        return TAXA_BASE.add(porKm).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getTipo() {
        return "PedidoEntrega";
    }
}