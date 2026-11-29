import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Template Method: calcularTotal() é o esqueleto; calcularTaxaEntrega() é o passo variável.
 * Prototype: clonar() copia o pedido (usado para repetir um pedido anterior).
 * Memento: o Pedido é o Originator (cria e restaura mementos de seu estado editável).
 */
public abstract class Pedido implements Cloneable {

    private int numero;
    private String nomeCliente;
    private List<ComponenteCardapio> itens = new ArrayList<>();
    private String observacao;
    private double distanciaKm;
    private BigDecimal totalPago = BigDecimal.ZERO;
    private HistoricoPedido historico = new HistoricoPedido();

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
        if (item == null) {
            throw new IllegalArgumentException("Item nulo");
        }
        itens.add(item);
    }

    public boolean removerItem(ComponenteCardapio item) {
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

    public String getTipo() {
        return "Pedido";
    }

    public String getInfo() {
        return getTipo() + "{" +
                "numero=" + numero +
                ", cliente='" + nomeCliente + '\'' +
                ", total=" + calcularTotal() +
                '}';
    }

    /** Pagamento à vista (1 parcela). */
    public void pagar(CalculoPagamento calculo) {
        pagar(calculo, 1);
    }

    /** O cliente escolhe a estratégia (Pix, Dinheiro, Débito, Crédito...). */
    public void pagar(CalculoPagamento calculo, int parcelas) {
        CalculadoraPagamento calculadora = new CalculadoraPagamento(calcularTotal(), parcelas);
        this.totalPago = calculadora.calcular(calculo);
    }

    // ---------------------------------------------------------------- Prototype

    /**
     * Cria uma cópia do pedido, do mesmo tipo (entrega ou retirada). A lista de itens é copiada
     * (alterar a cópia não afeta o original). Os itens em si são compartilhados, pois não mudam.
     * A cópia nasce como um pedido novo: sem número, sem pagamento e com histórico vazio.
     */
    public Pedido clonar() {
        try {
            Pedido copia = (Pedido) super.clone();
            copia.itens = new ArrayList<>(this.itens);
            copia.historico = new HistoricoPedido();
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

    /** Volta o pedido ao estado da foto. */
    public void restaurar(PedidoMemento memento) {
        this.itens = new ArrayList<>(memento.getItens());
        this.observacao = memento.getObservacao();
    }

    /** Guarda o estado atual no histórico, para poder desfazer depois. */
    public void salvarEstado() {
        historico.guardar(criarMemento());
    }

    /** Volta ao último estado salvo. */
    public void desfazer() {
        restaurar(historico.desfazer());
    }

    public boolean podeDesfazer() {
        return !historico.isVazio();
    }
}