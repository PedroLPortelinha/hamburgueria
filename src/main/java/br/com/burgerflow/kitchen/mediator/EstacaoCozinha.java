package br.com.burgerflow.kitchen.mediator;

import br.com.burgerflow.model.Pedido;
public abstract class EstacaoCozinha {
    protected MediadorCozinha mediador;
    protected EstacaoCozinha(){ }
    protected EstacaoCozinha(MediadorCozinha mediador){ this.mediador=mediador; }
    public abstract void preparar(Pedido pedido);
}
