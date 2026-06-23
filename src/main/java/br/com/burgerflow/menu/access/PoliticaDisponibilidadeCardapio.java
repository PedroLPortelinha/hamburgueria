package br.com.burgerflow.menu.access;

import br.com.burgerflow.model.ItemCardapio;
public class PoliticaDisponibilidadeCardapio {
    public boolean podeExibir(ItemCardapio item){ return item != null; }
    public boolean podeVender(ItemCardapio item){ return item != null && item.getPreco() >= 0.0; }
}
