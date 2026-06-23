package br.com.burgerflow.store;

import br.com.burgerflow.menu.access.CatalogoRealCardapio;
import br.com.burgerflow.menu.flyweight.BancoIngredientes;
public class BurgerFlowStore {
    private static final BurgerFlowStore INSTANCE = new BurgerFlowStore();
    private final ConfiguracaoLoja configuracao = new ConfiguracaoLoja();
    private final RegistroEstoque registroEstoque = new RegistroEstoque();
    private final BancoIngredientes bancoIngredientes = new BancoIngredientes();
    private final CatalogoRealCardapio catalogo = new CatalogoRealCardapio();
    private BurgerFlowStore(){ }
    public static BurgerFlowStore getInstance(){ return INSTANCE; }
    public ConfiguracaoLoja getConfiguracao(){ return configuracao; }
    public RegistroEstoque getRegistroEstoque(){ return registroEstoque; }
    public BancoIngredientes getBancoIngredientes(){ return bancoIngredientes; }
    public CatalogoRealCardapio getCatalogo(){ return catalogo; }
}
