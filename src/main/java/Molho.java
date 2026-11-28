import java.math.BigDecimal;

public class Molho extends AdicionalDecorator {

    public Molho(Lanche lanche) {
        super(lanche);
    }

    @Override
    protected String getNomeAdicional() {
        return "molho";
    }

    @Override
    protected BigDecimal getPrecoAdicional() {
        return new BigDecimal("1.50");
    }
}