package br.com.burgerflow.menu.factory.method;

import br.com.burgerflow.model.*;
public class CriadorBatata extends CriadorItemCardapio {
    public CriadorBatata(){ }
    protected ItemCardapio criarItem(String codigo){ return new ProdutoSimples(codigo, "Batata", 9.0); }
}
