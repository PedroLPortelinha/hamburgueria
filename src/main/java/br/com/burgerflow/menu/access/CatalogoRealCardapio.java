package br.com.burgerflow.menu.access;

import java.util.*;
import br.com.burgerflow.model.*;
import br.com.burgerflow.menu.iterator.CardapioIteravel;
public class CatalogoRealCardapio implements AcessoCardapio, CardapioIteravel {
    private final List<ItemCardapio> itens = new ArrayList<>();
    public CatalogoRealCardapio(){ if(itens.isEmpty()) itens.add(new Hamburguer()); }
    public void adicionarItem(ItemCardapio item){ itens.add(item); }
    public List<ItemCardapio> listarItensDisponiveis(){ return Collections.unmodifiableList(itens); }
    public ItemCardapio buscarItemPorCodigo(String codigo){ return itens.stream().filter(i -> i.getCodigo().equals(codigo)).findFirst().orElse(null); }
    public Iterator<ItemCardapio> iterator(){ return itens.iterator(); }
}
