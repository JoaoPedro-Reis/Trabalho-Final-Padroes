import java.util.Optional;

/**
 * Proxy virtual: só cria o CardapioReal na primeira vez que alguém precisa dele
 * (carregamento lazy). Depois disso apenas repassa as chamadas.
 */
public class CardapioProxy implements IConsultaCardapio {

    private CardapioReal real;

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
        return real().buscarPorNome(nome);
    }
}