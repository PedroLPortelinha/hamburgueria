package br.com.burgerflow.menu.factory.abstractfactory;

import br.com.burgerflow.model.*;
import br.com.burgerflow.store.BurgerFlowStore;
import br.com.burgerflow.menu.flyweight.*;
public class FabricaComboVeggie implements FabricaFamiliaCombo {
    private final BancoIngredientes banco = BurgerFlowStore.getInstance().getBancoIngredientes();
    public ItemCardapio criarHamburguer(){ Hamburguer h = new Hamburguer("H-VEGGIE", "Burger Veggie", 25.0); h.adicionarIngrediente(banco.obterIngrediente(new ChaveIngrediente("PAO"))); h.adicionarIngrediente(banco.obterIngrediente(new ChaveIngrediente("CARNE"))); return h; }
    public ItemCardapio criarAcompanhamento(){ return new ProdutoSimples("BAT-VEGGIE", "Batata Veggie", 9.0); }
    public ItemCardapio criarBebida(){ return new ProdutoSimples("BEB-VEGGIE", "Bebida Veggie", 7.0); }
    public ItemCardapio criarMolho(){ return new ProdutoSimples("MOL-VEGGIE", "Molho Veggie", 3.0); }
    public ItemCardapio criarComboCompleto(){ Combo c = new Combo("C-VEGGIE", "Combo Veggie"); c.adicionarItem(criarHamburguer()); c.adicionarItem(criarAcompanhamento()); c.adicionarItem(criarBebida()); c.adicionarItem(criarMolho()); return c; }
}
