package br.com.burgerflow.model;

import java.util.*;
import br.com.burgerflow.menu.flyweight.IngredienteCompartilhado;
import br.com.burgerflow.stock.visitor.VisitanteItem;
public class ProdutoSimples implements ItemCardapio {
    private String codigo;
    private String nome;
    private double preco;
    private final List<IngredienteCompartilhado> ingredientes = new ArrayList<>();
    public ProdutoSimples(){ this("PROD", "Produto Simples", 10.0); }
    public ProdutoSimples(String codigo, String nome, double preco){ this.codigo=codigo; this.nome=nome; this.preco=preco; }
    public void adicionarIngrediente(IngredienteCompartilhado ingrediente){ ingredientes.add(ingrediente); }
    public List<IngredienteCompartilhado> getIngredientes(){ return Collections.unmodifiableList(ingredientes); }
    public String getCodigo(){ return codigo; }
    public String getNome(){ return nome; }
    public double getPreco(){ return preco; }
    public void accept(VisitanteItem visitante){ visitante.visitar(this); }
}
