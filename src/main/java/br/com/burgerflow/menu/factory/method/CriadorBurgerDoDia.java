package br.com.burgerflow.menu.factory.method;

import br.com.burgerflow.model.*;
public class CriadorBurgerDoDia extends CriadorItemCardapio {
    public CriadorBurgerDoDia(){ }
    protected ItemCardapio criarItem(String codigo){ return new Hamburguer(codigo, "BurgerDoDia", 25.0); }
}
