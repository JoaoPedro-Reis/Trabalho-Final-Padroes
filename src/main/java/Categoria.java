import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Composite: grupo que contém itens e outras categorias (ex.: Lanches, Bebidas).
 * O preço de uma categoria é a soma de tudo que ela contém. Serve p organizar o cardapio
 */
public class Categoria extends ComponenteCardapio {

    private final String nome;
    private final List<ComponenteCardapio> filhos = new ArrayList<>();

    public Categoria(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        this.nome = nome;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public BigDecimal getPreco() {
        BigDecimal soma = BigDecimal.ZERO;
        for (ComponenteCardapio filho : filhos) {
            soma = soma.add(filho.getPreco());
        }
        return soma.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public void adicionar(ComponenteCardapio componente) {
        if (componente == null) {
            throw new IllegalArgumentException("Componente nulo");
        }
        filhos.add(componente);
    }

    @Override
    public void remover(ComponenteCardapio componente) {
        filhos.remove(componente);
    }

    @Override
    public List<ComponenteCardapio> getFilhos() {
        return Collections.unmodifiableList(filhos);
    }
}