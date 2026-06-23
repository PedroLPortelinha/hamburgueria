package br.com.burgerflow.promotion.chain;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.promotion.interpreter.ExpressaoPromocao;
public class DescontoCupom extends CalculadorDesconto {
    private final ExpressaoPromocao regra;
    public DescontoCupom(){ this(new br.com.burgerflow.promotion.interpreter.ExpressaoValorMinimo(20.0)); }
    public DescontoCupom(ExpressaoPromocao regra){ this.regra=regra; }
    protected double calcular(Pedido pedido, double valorAtual){ return regra.interpretar(pedido) ? Math.max(0.0, valorAtual - 5.0) : valorAtual; }
}
