import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Proxy virtual: só cria o CardapioReal na primeira vez que alguém precisa dele
 * (carregamento lazy) e guarda em cache o resultado das buscas por nome.
 */
public class CardapioProxy implements ConsultaCardapio {

    private CardapioReal real;
    private final Map<String, Optional<ComponenteCardapio>> cache = new HashMap<>();

    private CardapioReal real() {
        if (real == null) {
            real = new CardapioReal();
        }
        return real;
    }

    public boolean isCarregado() {
        return real != null;
    }

    @Override
    public ComponenteCardapio getRaiz() {
        return real().getRaiz();
    }

    @Override
    public Optional<ComponenteCardapio> buscarPorNome(String nome) {
        if (nome == null) {
            throw new IllegalArgumentException("Nome nulo");
        }
        return cache.computeIfAbsent(nome.toLowerCase(), chave -> real().buscarPorNome(nome));
    }
}