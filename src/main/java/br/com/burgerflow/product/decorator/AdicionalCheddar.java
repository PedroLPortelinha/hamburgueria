package br.com.burgerflow.product.decorator;

import br.com.burgerflow.model.ItemCardapio;
public class AdicionalCheddar extends AdicionalItem {
    public AdicionalCheddar(){ this(new br.com.burgerflow.model.Hamburguer()); }
    public AdicionalCheddar(ItemCardapio item){ super(item, "ADICIONALCHEDDAR", "Cheddar extra", 4.0); }
}
