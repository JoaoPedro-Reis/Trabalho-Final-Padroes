import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Template Method: calcularTotal() é o esqueleto; calcularTaxaEntrega() é o passo variável.
 * Prototype: clonar() copia o pedido (usado para repetir um pedido anterior).
 * Memento: o Pedido é o Originator (cria e restaura mementos de seu estado editável).
 * State: o Pedido é o contexto; o comportamento de avançar/cancelar vem do EstadoPedido atual.
 * Observer: o Pedido é o subject; os observadores são avisados a cada mudança de estado.
 */
public abstract class Pedido implements Cloneable {

    private int numero;
    private String nomeCliente;
    private List<ComponenteCardapio> itens = new ArrayList<>();
    private String observacao;
    private double distanciaKm;
    private BigDecimal totalPago = BigDecimal.ZERO;
    private HistoricoPedido historico = new HistoricoPedido();
    private EstadoPedido estado = new Aprovado();
    private List<ObservadorPedido> observadores = new ArrayList<>();

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public void adicionarItem(ComponenteCardapio item) {
        exigirEdicao();
        if (item == null) {
            throw new IllegalArgumentException("Item nulo");
        }
        itens.add(item);
    }

    public boolean removerItem(ComponenteCardapio item) {
        exigirEdicao();
        return itens.remove(item);
    }

    public List<ComponenteCardapio> getItens() {
        return Collections.unmodifiableList(itens);
    }

    /** Soma dos preços de todos os itens do pedido (lanches já com adicionais, bebidas, etc.). */
    public BigDecimal getValorItens() {
        BigDecimal soma = BigDecimal.ZERO;
        for (ComponenteCardapio item : itens) {
            soma = soma.add(item.getPreco());
        }
        return soma.setScale(2, RoundingMode.HALF_UP);
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        exigirEdicao();
        this.observacao = observacao;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        if (distanciaKm < 0) {
            throw new IllegalArgumentException("Distância inválida");
        }
        this.distanciaKm = distanciaKm;
    }

    public BigDecimal getTotalPago() {
        return totalPago;
    }

    public BigDecimal calcularTotal() {
        return getValorItens().add(calcularTaxaEntrega()).setScale(2, RoundingMode.HALF_UP);
    }

    /** Passo variável do Template Method. */
    public abstract BigDecimal calcularTaxaEntrega();

    /** Gancho do Template Method: retirada sobrescreve para false (não há rota nem entregador). */
    public boolean isEntrega() {
        return true;
    }

    public String getTipo() {
        return "Pedido";
    }

    public String getInfo() {
        return getTipo() + "{" +
                "numero=" + numero +
                ", cliente='" + nomeCliente + '\'' +
                ", estado=" + estado.getNome() +
                ", total=" + calcularTotal() +
                '}';
    }

    /** Pagamento à vista (1 parcela). */
    public void pagar(CalculoPagamento calculo) {
        pagar(calculo, 1);
    }

    /** O cliente escolhe a estratégia (Pix, Dinheiro, Débito, Crédito...). */
    public void pagar(CalculoPagamento calculo, int parcelas) {
        if (calculo == null) {
            throw new IllegalArgumentException("Forma de pagamento inválida");
        }
        this.totalPago = calculo.calcular(calcularTotal(), parcelas);
    }

    // ---------------------------------------------------------------- State

    public EstadoPedido getEstado() {
        return estado;
    }

    /** Avança para o próximo estado (quem decide qual é o estado atual). */
    public void avancar() {
        estado.avancar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    /** Usado pelos estados para trocar o estado do pedido. Avisa os observadores. */
    public void setEstado(EstadoPedido novoEstado) {
        this.estado = novoEstado;
        notificar();
    }

    private void exigirEdicao() {
        if (!estado.podeEditar()) {
            throw new IllegalStateException("Pedido " + estado.getNome() + " não pode mais ser editado");
        }
    }

    // ---------------------------------------------------------------- Observer

    public void adicionarObservador(ObservadorPedido observador) {
        if (observador == null) {
            throw new IllegalArgumentException("Observador nulo");
        }
        observadores.add(observador);
    }

    public void removerObservador(ObservadorPedido observador) {
        observadores.remove(observador);
    }

    private void notificar() {
        for (ObservadorPedido observador : new ArrayList<>(observadores)) {
            observador.atualizar(this);
        }
    }

    // ---------------------------------------------------------------- Prototype

    /**
     * Cria uma cópia do pedido, do mesmo tipo (entrega ou retirada). A lista de itens é copiada
     * (alterar a cópia não afeta o original). Os itens em si são compartilhados, pois não mudam.
     * A cópia nasce como um pedido novo: sem número, sem pagamento, no estado Aprovado,
     * sem observadores e com histórico vazio.
     */
    public Pedido clonar() {
        try {
            Pedido copia = (Pedido) super.clone();
            copia.itens = new ArrayList<>(this.itens);
            copia.historico = new HistoricoPedido();
            copia.observadores = new ArrayList<>();
            copia.estado = new Aprovado();
            copia.numero = 0;
            copia.totalPago = BigDecimal.ZERO;
            return copia;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    // ---------------------------------------------------------------- Memento

    /** Tira uma foto do estado editável (itens e observação). */
    public PedidoMemento criarMemento() {
        return new PedidoMemento(itens, observacao);
    }

    /** Volta o pedido ao estado da foto. Só é permitido enquanto o pedido pode ser editado. */
    public void restaurar(PedidoMemento memento) {
        exigirEdicao();
        this.itens = new ArrayList<>(memento.getItens());
        this.observacao = memento.getObservacao();
    }

    /** Guarda o estado atual no histórico, para poder desfazer depois. */
    public void salvarEstado() {
        historico.guardar(criarMemento());
    }

    /** Volta ao último estado salvo. */
    public void desfazer() {
        exigirEdicao();
        restaurar(historico.desfazer());
    }

    public boolean podeDesfazer() {
        return !historico.isVazio();
    }
}