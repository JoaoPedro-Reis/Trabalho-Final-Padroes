
import java.math.BigDecimal;
import java.math.RoundingMode;

public class PagamentoDinheiroPix implements ICalculoPagamento {

    @Override
    public BigDecimal calcular(BigDecimal valor, int parcelas) {
        return valor.multiply(new BigDecimal("0.95"))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
