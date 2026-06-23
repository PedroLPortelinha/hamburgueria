package br.com.burgerflow.model;

import java.util.*;
import br.com.burgerflow.menu.flyweight.IngredienteCompartilhado;
import br.com.burgerflow.stock.visitor.VisitanteItem;
public class Hamburguer implements ItemCardapio {
    private String codigo;
    private String nome;
    private double precoBase;
    private final List<IngredienteCompartilhado> ingredientes = new ArrayList<>();
    public Hamburguer(){ this("BURGER", "Hamburguer da Casa", 25.0); }
    public Hamburguer(String codigo, String nome, double precoBase){ this.codigo=codigo; this.nome=nome; this.precoBase=precoBase; }
    public void adicionarIngrediente(IngredienteCompartilhado ingrediente){ ingredientes.add(ingrediente); }
    public List<IngredienteCompartilhado> getIngredientes(){ return Collections.unmodifiableList(ingredientes); }
    public String getCodigo(){ return codigo; }
    public String getNome(){ return nome; }
    public double getPreco(){ return precoBase; }
    public void accept(VisitanteItem visitante){ visitante.visitar(this); }
}
