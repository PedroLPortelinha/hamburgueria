package br.com.burgerflow.product.decorator;

import br.com.burgerflow.model.ItemCardapio;
import br.com.burgerflow.stock.visitor.VisitanteItem;
public abstract class AdicionalItem implements ItemCardapio {
    protected ItemCardapio itemDecorado;
    protected String codigo;
    protected String nome;
    protected double precoAdicional;
    protected AdicionalItem(){ }
    protected AdicionalItem(ItemCardapio itemDecorado, String codigo, String nome, double precoAdicional){ this.itemDecorado=itemDecorado; this.codigo=codigo; this.nome=nome; this.precoAdicional=precoAdicional; }
    public String getCodigo(){ return itemDecorado.getCodigo()+"+"+codigo; }
    public String getNome(){ return itemDecorado.getNome()+" com "+nome; }
    public double getPreco(){ return itemDecorado.getPreco()+precoAdicional; }
    public ItemCardapio getItemDecorado(){ return itemDecorado; }
    public void accept(VisitanteItem visitante){ visitante.visitar(this); itemDecorado.accept(visitante); }
}
