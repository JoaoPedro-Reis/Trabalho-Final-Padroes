import java.util.Optional;

/** Interface comum ao sujeito real e ao Proxy do cardápio. */
public interface ConsultaCardapio {

    ComponenteCardapio getRaiz();

    Optional<ComponenteCardapio> buscarPorNome(String nome);
}