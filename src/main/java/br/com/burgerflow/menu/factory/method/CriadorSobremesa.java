package br.com.burgerflow.menu.factory.method;

import br.com.burgerflow.model.*;
public class CriadorSobremesa extends CriadorItemCardapio {
    public CriadorSobremesa(){ }
    protected ItemCardapio criarItem(String codigo){ return new ProdutoSimples(codigo, "Sobremesa", 11.0); }
}
