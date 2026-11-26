import java.math.BigDecimal;

/** Contexto do Strategy. */
public class CalculadoraPagamento {

    private final BigDecimal valor;
    private final int parcelas;

    public CalculadoraPagamento(BigDecimal valor, int parcelas) {
        this.valor = valor;
        this.parcelas = parcelas;
    }

    public BigDecimal calcular(CalculoPagamento calculo) {
        return calculo.calcular(valor, parcelas);
    }
}