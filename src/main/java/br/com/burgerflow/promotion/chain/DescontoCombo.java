package br.com.burgerflow.promotion.chain;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.promotion.interpreter.ExpressaoPromocao;
public class DescontoCombo extends CalculadorDesconto {
    private final ExpressaoPromocao regra;
    public DescontoCombo(){ this(new br.com.burgerflow.promotion.interpreter.ExpressaoPossuiCombo()); }
    public DescontoCombo(ExpressaoPromocao regra){ this.regra=regra; }
    protected double calcular(Pedido pedido, double valorAtual){ return regra.interpretar(pedido) ? Math.max(0.0, valorAtual - 4.0) : valorAtual; }
}
