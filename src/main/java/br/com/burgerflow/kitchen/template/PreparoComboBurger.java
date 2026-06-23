package br.com.burgerflow.kitchen.template;

import br.com.burgerflow.model.Pedido;
public class PreparoComboBurger extends TemplatePreparoRefeicao {
    private String etapa = "novo";
    protected void separarIngredientes(Pedido pedido){ etapa = "ingredientes"; }
    protected void prepararPrincipal(Pedido pedido){ etapa = "principal"; }
    protected void prepararAcompanhamentos(Pedido pedido){ etapa = "acompanhamentos"; }
    protected void prepararBebidas(Pedido pedido){ etapa = "bebidas"; }
    protected void embalar(Pedido pedido){ etapa = "embalado"; }
    public String getEtapa(){ return etapa; }
}
