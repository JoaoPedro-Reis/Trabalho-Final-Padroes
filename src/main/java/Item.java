import java.math.BigDecimal;
import java.math.RoundingMode;

/** Composite: folha. Um produto simples do cardápio (lanche, bebida, sobremesa, batata). */
public class Item extends ComponenteCardapio {

    private final String nome;
    private final BigDecimal preco;

    public Item(String nome, BigDecimal preco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        if (preco == null || preco.signum() < 0) {
            throw new IllegalArgumentException("Preço inválido");
        }
        this.nome = nome;
        this.preco = preco.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public BigDecimal getPreco() {
        return preco;
    }
}