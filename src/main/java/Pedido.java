import java.math.BigDecimal;
import java.math.RoundingMode;

/** Template Method: calcularTotal() é o esqueleto; calcularTaxaEntrega() é o passo variável. */
public abstract class Pedido {

    private int numero;
    private String nomeCliente;
    private BigDecimal valorLanche = BigDecimal.ZERO;
    private double distanciaKm;
    private BigDecimal totalPago = BigDecimal.ZERO;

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

    public BigDecimal getValorLanche() {
        return valorLanche;
    }

    public void setValorLanche(BigDecimal valorLanche) {
        if (valorLanche == null || valorLanche.signum() < 0) {
            throw new IllegalArgumentException("Valor do lanche inválido");
        }
        this.valorLanche = valorLanche;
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
        return valorLanche.add(calcularTaxaEntrega()).setScale(2, RoundingMode.HALF_UP);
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
}