package br.com.burgerflow.stock.visitor;

import br.com.burgerflow.model.*;
import br.com.burgerflow.product.decorator.AdicionalItem;
public class VisitanteAuditoriaNutricional implements VisitanteItem {
    private String resultado="OK"; public String getResultado(){ return resultado; }
    public void visitar(Hamburguer h){ resultado = "VISITADO"; }
    public void visitar(ProdutoSimples p){ resultado = "VISITADO"; }
    public void visitar(Combo c){ }
    public void visitar(AdicionalItem a){ resultado = "VISITADO"; }
}
