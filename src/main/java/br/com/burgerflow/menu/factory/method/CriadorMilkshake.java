package br.com.burgerflow.menu.factory.method;

import br.com.burgerflow.model.*;
public class CriadorMilkshake extends CriadorItemCardapio {
    public CriadorMilkshake(){ }
    protected ItemCardapio criarItem(String codigo){ return new ProdutoSimples(codigo, "Milkshake", 12.0); }
}
