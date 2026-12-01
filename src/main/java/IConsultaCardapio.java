import java.util.Optional;

/** Interface comum ao sujeito real e ao Proxy do cardápio. */
public interface IConsultaCardapio {

    ComponenteCardapio getRaiz();

    Optional<ComponenteCardapio> buscarPorNome(String nome);
}