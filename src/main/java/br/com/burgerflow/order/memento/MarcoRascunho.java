package br.com.burgerflow.order.memento;

public class MarcoRascunho {
    private String descricao; private MemoriaPedido memoria;
    public MarcoRascunho(){ this("marco", new MemoriaPedido()); }
    public MarcoRascunho(String descricao, MemoriaPedido memoria){ this.descricao=descricao; this.memoria=memoria; }
    public String getDescricao(){ return descricao; }
    public MemoriaPedido getMemoria(){ return memoria; }
}
