import java.math.BigDecimal;

/** Strategy: cada forma de pagamento define como o valor final é calculado. */
public interface CalculoPagamento {

    BigDecimal calcular(BigDecimal valor, int parcelas);
}