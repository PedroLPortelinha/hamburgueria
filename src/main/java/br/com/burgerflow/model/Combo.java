package br.com.burgerflow.model;

import java.util.*;
import br.com.burgerflow.stock.visitor.VisitanteItem;
public class Combo implements ItemCardapio {
    private String codigo;
    private String nome;
    private final List<ItemCardapio> itens = new ArrayList<>();
    public Combo(){ this("COMBO", "Combo BurgerFlow"); }
    public Combo(String codigo, String nome){ this.codigo=codigo; this.nome=nome; }
    public void adicionarItem(ItemCardapio item){ itens.add(item); }
    public void removerItem(ItemCardapio item){ itens.remove(item); }
    public List<ItemCardapio> getItens(){ return Collections.unmodifiableList(itens); }
    public String getCodigo(){ return codigo; }
    public String getNome(){ return nome; }
    public double getPreco(){ return itens.stream().mapToDouble(ItemCardapio::getPreco).sum(); }
    public void accept(VisitanteItem visitante){ visitante.visitar(this); for(ItemCardapio item: itens){ item.accept(visitante); } }
}
