import java.math.BigDecimal;

public class QueijoExtra extends AdicionalDecorator {

    public QueijoExtra(Lanche lanche) {
        super(lanche);
    }

    @Override
    protected String getNomeAdicional() {
        return "queijo extra";
    }

    @Override
    protected BigDecimal getPrecoAdicional() {
        return new BigDecimal("2.50");
    }
}