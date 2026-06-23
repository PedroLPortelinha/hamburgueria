package br.com.burgerflow.menu.factory.method;

import br.com.burgerflow.model.ItemCardapio;
public abstract class CriadorItemCardapio {
    public ItemCardapio criar(String codigo){ return criarItem(codigo); }
    protected abstract ItemCardapio criarItem(String codigo);
}
