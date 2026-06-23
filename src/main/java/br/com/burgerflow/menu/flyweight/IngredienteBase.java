package br.com.burgerflow.menu.flyweight;

public class IngredienteBase implements IngredienteCompartilhado {
    private ChaveIngrediente chave;
    private String nome;
    private String categoria;
    public IngredienteBase(){ this(new ChaveIngrediente(), "Ingrediente", "GERAL"); }
    public IngredienteBase(ChaveIngrediente chave, String nome, String categoria){ this.chave=chave; this.nome=nome; this.categoria=categoria; }
    public ChaveIngrediente getChave(){ return chave; }
    public String getNome(){ return nome; }
    public String getCategoria(){ return categoria; }
}
