package br.com.burgerflow.order.memento;

import br.com.burgerflow.model.*;
public class MemoriaPedido {
    private final Pedido snapshot;
    public MemoriaPedido(){ this(new Pedido()); }
    public MemoriaPedido(Pedido pedido){ Pedido copia = new Pedido(pedido.getCliente()); for(ItemCardapio item: pedido.getItens()){ copia.adicionarItem(item); } this.snapshot=copia; }
    public Pedido getSnapshot(){ return snapshot; }
}
