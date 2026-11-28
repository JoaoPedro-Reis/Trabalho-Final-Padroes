import java.math.BigDecimal;

public class Bacon extends AdicionalDecorator {

    public Bacon(Lanche lanche) {
        super(lanche);
    }

    @Override
    protected String getNomeAdicional() {
        return "bacon";
    }

    @Override
    protected BigDecimal getPrecoAdicional() {
        return new BigDecimal("3.50");
    }
}