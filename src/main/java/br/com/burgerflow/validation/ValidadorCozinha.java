package br.com.burgerflow.validation;

import br.com.burgerflow.model.*;
import br.com.burgerflow.stock.visitor.VisitanteConsumoEstoque;
public class ValidadorCozinha extends ValidadorPedido {
    private final VisitanteConsumoEstoque visitante;
    public ValidadorCozinha(){ this(new VisitanteConsumoEstoque()); }
    public ValidadorCozinha(VisitanteConsumoEstoque visitante){ this.visitante = visitante; }
    protected boolean checar(Pedido pedido){ visitante.reiniciar(); for(ItemCardapio item : pedido.getItens()){ item.accept(visitante); } return visitante.isEstoqueDisponivel(); }
}
