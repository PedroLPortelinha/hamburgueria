package br.com.burgerflow.product.decorator;

import br.com.burgerflow.model.ItemCardapio;
public class AdicionalMolhoPicante extends AdicionalItem {
    public AdicionalMolhoPicante(){ this(new br.com.burgerflow.model.Hamburguer()); }
    public AdicionalMolhoPicante(ItemCardapio item){ super(item, "ADICIONALMOLHOPICANTE", "Molho picante", 2.0); }
}
