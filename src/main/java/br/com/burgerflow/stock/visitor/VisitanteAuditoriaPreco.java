package br.com.burgerflow.stock.visitor;

import br.com.burgerflow.model.*;
import br.com.burgerflow.product.decorator.AdicionalItem;
public class VisitanteAuditoriaPreco implements VisitanteItem {
    private double total; public double getTotal(){ return total; }
    public void visitar(Hamburguer h){ total += h.getPreco(); }
    public void visitar(ProdutoSimples p){ total += p.getPreco(); }
    public void visitar(Combo c){ }
    public void visitar(AdicionalItem a){ total += a.getPreco(); }
}
