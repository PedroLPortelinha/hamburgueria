package br.com.burgerflow.promotion.interpreter;

import br.com.burgerflow.model.Pedido;
public class ExpressaoOu implements ExpressaoPromocao {
    private ExpressaoPromocao esquerda; private ExpressaoPromocao direita;
    public ExpressaoOu(){ this(new ExpressaoValorMinimo(0), new ExpressaoValorMinimo(0)); }
    public ExpressaoOu(ExpressaoPromocao esquerda, ExpressaoPromocao direita){ this.esquerda=esquerda; this.direita=direita; }
    public boolean interpretar(Pedido pedido){ return esquerda.interpretar(pedido) || direita.interpretar(pedido); }
}
