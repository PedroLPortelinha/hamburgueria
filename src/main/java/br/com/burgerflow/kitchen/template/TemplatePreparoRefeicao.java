package br.com.burgerflow.kitchen.template;

import br.com.burgerflow.model.Pedido;
public abstract class TemplatePreparoRefeicao {
    public final void preparar(Pedido pedido){ separarIngredientes(pedido); prepararPrincipal(pedido); prepararAcompanhamentos(pedido); prepararBebidas(pedido); embalar(pedido); }
    protected abstract void separarIngredientes(Pedido pedido);
    protected abstract void prepararPrincipal(Pedido pedido);
    protected abstract void prepararAcompanhamentos(Pedido pedido);
    protected abstract void prepararBebidas(Pedido pedido);
    protected abstract void embalar(Pedido pedido);
}
