import java.math.BigDecimal;

/** Strategy: o valor final é calculado de acordo com cada forma de pagamento */
public interface CalculoPagamento {

    BigDecimal calcular(BigDecimal valor, int parcelas);
}