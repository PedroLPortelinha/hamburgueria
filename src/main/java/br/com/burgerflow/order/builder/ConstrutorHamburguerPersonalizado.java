package br.com.burgerflow.order.builder;

import br.com.burgerflow.model.*;
import br.com.burgerflow.menu.flyweight.IngredienteCompartilhado;
public class ConstrutorHamburguerPersonalizado {
    private final Hamburguer hamburguer = new Hamburguer("CUSTOM", "Burger Personalizado", 30.0);
    public ConstrutorHamburguerPersonalizado comPao(IngredienteCompartilhado ingrediente){ hamburguer.adicionarIngrediente(ingrediente); return this; }
    public ConstrutorHamburguerPersonalizado comProteina(IngredienteCompartilhado ingrediente){ hamburguer.adicionarIngrediente(ingrediente); return this; }
    public ConstrutorHamburguerPersonalizado comQueijo(IngredienteCompartilhado ingrediente){ hamburguer.adicionarIngrediente(ingrediente); return this; }
    public ConstrutorHamburguerPersonalizado comMolho(IngredienteCompartilhado ingrediente){ hamburguer.adicionarIngrediente(ingrediente); return this; }
    public ItemCardapio build(){ return hamburguer; }
}
