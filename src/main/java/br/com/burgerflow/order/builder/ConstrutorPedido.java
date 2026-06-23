package br.com.burgerflow.order.builder;

import br.com.burgerflow.model.*;
public class ConstrutorPedido {
    private Pedido pedido = new Pedido();
    public ConstrutorPedido paraCliente(Cliente cliente){ pedido = new Pedido(cliente); return this; }
    public ConstrutorPedido comItem(ItemCardapio item){ pedido.adicionarItem(item); return this; }
    public ConstrutorPedido comDesconto(double valor){ pedido.aplicarDesconto(valor); return this; }
    public Pedido build(){ return pedido; }
}
