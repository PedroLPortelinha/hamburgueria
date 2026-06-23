package br.com.burgerflow.stock;

public class MovimentoEstoque {
    private String codigoIngrediente; private int quantidade;
    public MovimentoEstoque(){ this("ING", 1); }
    public MovimentoEstoque(String codigoIngrediente, int quantidade){ this.codigoIngrediente=codigoIngrediente; this.quantidade=quantidade; }
    public String getCodigoIngrediente(){ return codigoIngrediente; }
    public int getQuantidade(){ return quantidade; }
}
