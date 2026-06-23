package br.com.burgerflow.product.decorator;

import br.com.burgerflow.model.ItemCardapio;
public class AdicionalCarneDupla extends AdicionalItem {
    public AdicionalCarneDupla(){ this(new br.com.burgerflow.model.Hamburguer()); }
    public AdicionalCarneDupla(ItemCardapio item){ super(item, "ADICIONALCARNEDUPLA", "Carne dupla", 8.0); }
}
