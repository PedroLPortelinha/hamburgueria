package br.com.burgerflow.menu.access;

import br.com.burgerflow.model.ItemCardapio;
import java.util.List;
public interface AcessoCardapio {
    List<ItemCardapio> listarItensDisponiveis();
    ItemCardapio buscarItemPorCodigo(String codigo);
}
