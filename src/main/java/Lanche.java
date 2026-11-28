/**
 * Tipo comum de tudo que pode receber adicionais: o lanche base (Hamburguer) e os
 * próprios decorators (AdicionalDecorator). Itens como bebida e batata NÃO são Lanche,
 * então o compilador impede new Bacon(refrigerante).
 */
public abstract class Lanche extends ComponenteCardapio {
}