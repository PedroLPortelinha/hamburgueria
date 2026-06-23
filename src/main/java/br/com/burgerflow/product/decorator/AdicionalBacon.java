package br.com.burgerflow.product.decorator;

import br.com.burgerflow.model.ItemCardapio;
public class AdicionalBacon extends AdicionalItem {
    public AdicionalBacon(){ this(new br.com.burgerflow.model.Hamburguer()); }
    public AdicionalBacon(ItemCardapio item){ super(item, "ADICIONALBACON", "Bacon defumado", 5.0); }
}
