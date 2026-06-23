package br.com.burgerflow.order.builder;

import br.com.burgerflow.model.Pedido;
public class RascunhoPedido {
    private Pedido pedido;
    public RascunhoPedido(){ this(new Pedido()); }
    public RascunhoPedido(Pedido pedido){ this.pedido=pedido; }
    public Pedido getPedido(){ return pedido; }
}
