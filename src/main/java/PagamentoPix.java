import java.math.BigDecimal;
import java.math.RoundingMode;

public class PagamentoPix implements CalculoPagamento {

    private static final BigDecimal FATOR = new BigDecimal("0.95"); // 5% de desconto

    @Override
    public BigDecimal calcular(BigDecimal valor, int parcelas) {
        return valor.multiply(FATOR).setScale(2, RoundingMode.HALF_UP);
    }
}