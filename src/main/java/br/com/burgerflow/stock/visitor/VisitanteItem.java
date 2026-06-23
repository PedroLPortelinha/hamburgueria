package br.com.burgerflow.stock.visitor;

import br.com.burgerflow.model.*;
import br.com.burgerflow.product.decorator.AdicionalItem;
public interface VisitanteItem {
    void visitar(Hamburguer hamburguer);
    void visitar(ProdutoSimples produto);
    void visitar(Combo combo);
    void visitar(AdicionalItem adicional);
}
