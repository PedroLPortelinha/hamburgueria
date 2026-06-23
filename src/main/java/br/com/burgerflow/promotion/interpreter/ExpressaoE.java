package br.com.burgerflow.promotion.interpreter;

import br.com.burgerflow.model.Pedido;
public class ExpressaoE implements ExpressaoPromocao {
    private ExpressaoPromocao esquerda; private ExpressaoPromocao direita;
    public ExpressaoE(){ this(new ExpressaoValorMinimo(0), new ExpressaoValorMinimo(0)); }
    public ExpressaoE(ExpressaoPromocao esquerda, ExpressaoPromocao direita){ this.esquerda=esquerda; this.direita=direita; }
    public boolean interpretar(Pedido pedido){ return esquerda.interpretar(pedido) && direita.interpretar(pedido); }
}
