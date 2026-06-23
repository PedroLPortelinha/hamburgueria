package br.com.burgerflow.promotion.chain;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.promotion.interpreter.ExpressaoPromocao;
public class DescontoHappyHour extends CalculadorDesconto {
    private final ExpressaoPromocao regra;
    public DescontoHappyHour(){ this(new br.com.burgerflow.promotion.interpreter.ExpressaoPeriodoDia("NOITE")); }
    public DescontoHappyHour(ExpressaoPromocao regra){ this.regra=regra; }
    protected double calcular(Pedido pedido, double valorAtual){ return regra.interpretar(pedido) ? Math.max(0.0, valorAtual - 2.0) : valorAtual; }
}
