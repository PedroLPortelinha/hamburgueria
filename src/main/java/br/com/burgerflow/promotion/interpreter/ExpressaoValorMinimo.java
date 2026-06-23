package br.com.burgerflow.promotion.interpreter;

import br.com.burgerflow.model.Pedido;
public class ExpressaoValorMinimo implements ExpressaoPromocao {
    private double minimo;
    public ExpressaoValorMinimo(){ this(30.0); }
    public ExpressaoValorMinimo(double minimo){ this.minimo=minimo; }
    public boolean interpretar(Pedido pedido){ return pedido.calcularSubtotal() >= minimo; }
}
