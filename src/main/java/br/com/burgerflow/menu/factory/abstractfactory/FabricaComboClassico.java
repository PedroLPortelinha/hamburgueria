package br.com.burgerflow.menu.factory.abstractfactory;

import br.com.burgerflow.model.*;
import br.com.burgerflow.store.BurgerFlowStore;
import br.com.burgerflow.menu.flyweight.*;
public class FabricaComboClassico implements FabricaFamiliaCombo {
    private final BancoIngredientes banco = BurgerFlowStore.getInstance().getBancoIngredientes();
    public ItemCardapio criarHamburguer(){ Hamburguer h = new Hamburguer("H-CLASSICO", "Burger Clássico", 25.0); h.adicionarIngrediente(banco.obterIngrediente(new ChaveIngrediente("PAO"))); h.adicionarIngrediente(banco.obterIngrediente(new ChaveIngrediente("CARNE"))); return h; }
    public ItemCardapio criarAcompanhamento(){ return new ProdutoSimples("BAT-CLASSICO", "Batata Clássico", 9.0); }
    public ItemCardapio criarBebida(){ return new ProdutoSimples("BEB-CLASSICO", "Bebida Clássico", 7.0); }
    public ItemCardapio criarMolho(){ return new ProdutoSimples("MOL-CLASSICO", "Molho Clássico", 3.0); }
    public ItemCardapio criarComboCompleto(){ Combo c = new Combo("C-CLASSICO", "Combo Clássico"); c.adicionarItem(criarHamburguer()); c.adicionarItem(criarAcompanhamento()); c.adicionarItem(criarBebida()); c.adicionarItem(criarMolho()); return c; }
}
