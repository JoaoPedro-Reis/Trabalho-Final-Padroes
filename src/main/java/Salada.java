import java.math.BigDecimal;

public class Salada extends AdicionalDecorator {

    public Salada(Lanche lanche) {
        super(lanche);
    }

    @Override
    protected String getNomeAdicional() {
        return "salada";
    }

    @Override
    protected BigDecimal getPrecoAdicional() {
        return new BigDecimal("2.00");
    }
}