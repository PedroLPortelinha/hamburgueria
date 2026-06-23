package br.com.burgerflow.menu.factory.abstractfactory;

import br.com.burgerflow.model.ItemCardapio;
public interface FabricaFamiliaCombo {
    ItemCardapio criarHamburguer();
    ItemCardapio criarAcompanhamento();
    ItemCardapio criarBebida();
    ItemCardapio criarMolho();
    ItemCardapio criarComboCompleto();
}
