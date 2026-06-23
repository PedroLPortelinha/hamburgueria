package br.com.burgerflow.menu.iterator;

import java.util.*;
import br.com.burgerflow.model.*;
public class IteradorItensCombo implements Iterator<ItemCardapio> {
    private final Iterator<ItemCardapio> interno;
    public IteradorItensCombo(){ this(new Combo()); }
    public IteradorItensCombo(Combo combo){ this.interno = combo.getItens().iterator(); }
    public boolean hasNext(){ return interno.hasNext(); }
    public ItemCardapio next(){ return interno.next(); }
}
