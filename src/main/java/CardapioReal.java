import java.math.BigDecimal;
import java.util.Optional;

/** Proxy: cria e disponibiliza o cardapio real.  */
public class CardapioReal implements IConsultaCardapio {

    private final Categoria raiz;

    public CardapioReal() {
        this.raiz = carregar();
    } /// construtor chama carregar() e guarda o cardapio em raiz

    private Categoria carregar() { /// montagem do cardapio, com suas categorias
        Categoria cardapio = new Categoria("Cardápio");

        Categoria lanches = new Categoria("Lanches");
        Hamburguer hamburguer = new Hamburguer();
        lanches.adicionar(hamburguer);

        Categoria bebidas = new Categoria("Bebidas");
        Item refrigerante = new Item("Refrigerante", new BigDecimal("6.00"));
        Item suco = new Item("Suco", new BigDecimal("8.00"));
        bebidas.adicionar(refrigerante);
        bebidas.adicionar(suco);

        cardapio.adicionar(lanches);
        cardapio.adicionar(bebidas);
        return cardapio;
    }


/// metodos da interface:
    @Override
    public ComponenteCardapio getRaiz() {
        return raiz;
    }

    /// buscarPorNome é o metodo disponibilizado pra quem usa a interface, buscar é quem percorre as categorias pra achar o item desejado
    @Override
    public Optional<ComponenteCardapio> buscarPorNome(String nome) {
        return buscar(raiz, nome);
    }

    private Optional<ComponenteCardapio> buscar(ComponenteCardapio atual, String nome) {
        if (atual.getNome().equalsIgnoreCase(nome)) {
            return Optional.of(atual);
        }
        for (ComponenteCardapio filho : atual.getFilhos()) {
            Optional<ComponenteCardapio> resultado = buscar(filho, nome);
            if (resultado.isPresent()) {
                return resultado;
            }
        }
        return Optional.empty();
    }
}