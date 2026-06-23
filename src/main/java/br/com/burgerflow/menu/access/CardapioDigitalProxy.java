package br.com.burgerflow.menu.access;

import java.util.*;
import java.util.stream.*;
import br.com.burgerflow.model.ItemCardapio;
import br.com.burgerflow.store.BurgerFlowStore;
public class CardapioDigitalProxy implements AcessoCardapio {
    private final BurgerFlowStore loja;
    private final CatalogoRealCardapio catalogo;
    private final PoliticaDisponibilidadeCardapio politica;
    public CardapioDigitalProxy(){ this(BurgerFlowStore.getInstance()); }
    public CardapioDigitalProxy(BurgerFlowStore loja){ this.loja=loja; this.catalogo=loja.getCatalogo(); this.politica=new PoliticaDisponibilidadeCardapio(); }
    public List<ItemCardapio> listarItensDisponiveis(){ if(!loja.getConfiguracao().isAberta()) return Collections.emptyList(); return catalogo.listarItensDisponiveis().stream().filter(politica::podeExibir).collect(Collectors.toList()); }
    public ItemCardapio buscarItemPorCodigo(String codigo){ ItemCardapio item = catalogo.buscarItemPorCodigo(codigo); return politica.podeVender(item) ? item : null; }
}
