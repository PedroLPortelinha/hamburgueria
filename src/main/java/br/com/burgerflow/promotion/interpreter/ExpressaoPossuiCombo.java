package br.com.burgerflow.promotion.interpreter;

import br.com.burgerflow.model.*;
public class ExpressaoPossuiCombo implements ExpressaoPromocao {
    public boolean interpretar(Pedido pedido){ return pedido.getItens().stream().anyMatch(i -> i instanceof Combo); }
}
