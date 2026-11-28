import java.math.BigDecimal;

public class Cebola extends AdicionalDecorator {

    public Cebola(Lanche lanche) {
        super(lanche);
    }

    @Override
    protected String getNomeAdicional() {
        return "cebola";
    }

    @Override
    protected BigDecimal getPrecoAdicional() {
        return new BigDecimal("1.50");
    }
}