package br.com.burgerflow.model;

public class Cliente {
    private String id;
    private String nome;
    private String categoria;
    private String destinoNotificacao;

    public Cliente() { this("C1", "Cliente", "PADRAO", "cliente@burgerflow.com"); }
    public Cliente(String id, String nome, String categoria, String destinoNotificacao) {
        this.id=id; this.nome=nome; this.categoria=categoria; this.destinoNotificacao=destinoNotificacao;
    }
    public String getId(){ return id; }
    public String getNome(){ return nome; }
    public String getCategoria(){ return categoria; }
    public String getDestinoNotificacao(){ return destinoNotificacao; }
}
