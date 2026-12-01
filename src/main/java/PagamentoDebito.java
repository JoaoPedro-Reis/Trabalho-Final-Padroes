import java.math.BigDecimal;
import java.math.RoundingMode;

public class PagamentoDebito implements ICalculoPagamento {

    @Override
    public BigDecimal calcular(BigDecimal valor, int parcelas) {
        return valor.setScale(2, RoundingMode.HALF_UP); // sem taxa
    }
}