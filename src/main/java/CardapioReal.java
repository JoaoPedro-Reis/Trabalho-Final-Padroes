import java.math.BigDecimal;
import java.util.Optional;

/** Proxy: sujeito real. Montar o cardápio simula uma carga custosa (ex.: leitura do banco). */
public class CardapioReal implements ConsultaCardapio {

    private final Categoria raiz;

    public CardapioReal() {
        this.raiz = carregar();
    }

    private Categoria carregar() {
        Categoria cardapio = new Categoria("Cardápio");

        Categoria lanches = new Categoria("Lanches");
        Hamburguer hamburguer = new Hamburguer();
        lanches.adicionar(hamburguer);

        Categoria bebidas = new Categoria("Bebidas");
        Item refrigerante = new Item("Refrigerante", new BigDecimal("6.00"));
        Item suco = new Item("Suco", new BigDecimal("8.00"));
        bebidas.adicionar(refrigerante);
        bebidas.adicionar(suco);

        Categoria combos = new Categoria("Combos");
        Combo comboClassico = new Combo("Combo Clássico", new BigDecimal("0.10"));
        comboClassico.adicionar(hamburguer);
        comboClassico.adicionar(refrigerante);
        combos.adicionar(comboClassico);

        cardapio.adicionar(lanches);
        cardapio.adicionar(bebidas);
        cardapio.adicionar(combos);
        return cardapio;
    }

    @Override
    public ComponenteCardapio getRaiz() {
        return raiz;
    }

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