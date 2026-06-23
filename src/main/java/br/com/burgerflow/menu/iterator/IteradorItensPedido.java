package br.com.burgerflow.menu.iterator;

import java.util.*;
import br.com.burgerflow.model.*;
public class IteradorItensPedido implements Iterator<ItemCardapio> {
    private final Iterator<ItemCardapio> interno;
    public IteradorItensPedido(){ this(new Pedido()); }
    public IteradorItensPedido(Pedido pedido){ this.interno = pedido.getItens().iterator(); }
    public boolean hasNext(){ return interno.hasNext(); }
    public ItemCardapio next(){ return interno.next(); }
}
