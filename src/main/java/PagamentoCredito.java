import java.math.BigDecimal;
import java.math.RoundingMode;

public class PagamentoCredito implements ICalculoPagamento {

    private static final BigDecimal JUROS_POR_PARCELA = new BigDecimal("0.02"); // 2% por parcela

    @Override
    public BigDecimal calcular(BigDecimal valor, int parcelas) {
        if (parcelas < 1) {
            throw new IllegalArgumentException("Número de parcelas inválido");
        }
        if (parcelas == 1) {
            return valor.setScale(2, RoundingMode.HALF_UP); // à vista, sem juros
        }
        BigDecimal fator = BigDecimal.ONE.add(JUROS_POR_PARCELA.multiply(BigDecimal.valueOf(parcelas)));
        return valor.multiply(fator).setScale(2, RoundingMode.HALF_UP);
    }
}