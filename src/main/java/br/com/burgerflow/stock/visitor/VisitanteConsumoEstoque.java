package br.com.burgerflow.stock.visitor;

import br.com.burgerflow.model.*;
import br.com.burgerflow.product.decorator.AdicionalItem;
import br.com.burgerflow.menu.flyweight.*;
import br.com.burgerflow.store.*;
public class VisitanteConsumoEstoque implements VisitanteItem {
    private final RegistroEstoque estoque;
    private boolean estoqueDisponivel = true;
    public VisitanteConsumoEstoque(){ this(BurgerFlowStore.getInstance().getRegistroEstoque()); }
    public VisitanteConsumoEstoque(RegistroEstoque estoque){ this.estoque=estoque; }
    public void reiniciar(){ estoqueDisponivel=true; }
    private void consumir(IngredienteCompartilhado ingrediente){ ChaveIngrediente chave = ingrediente.getChave(); if(!estoque.possui(chave, 1)){ estoqueDisponivel=false; } else { estoque.baixar(chave,1); } }
    public void visitar(Hamburguer h){ h.getIngredientes().forEach(this::consumir); }
    public void visitar(ProdutoSimples p){ p.getIngredientes().forEach(this::consumir); }
    public void visitar(Combo c){ }
    public void visitar(AdicionalItem a){ }
    public boolean isEstoqueDisponivel(){ return estoqueDisponivel; }
}
