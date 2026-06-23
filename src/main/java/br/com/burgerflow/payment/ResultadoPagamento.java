package br.com.burgerflow.payment;

public class ResultadoPagamento {
    private boolean aprovado; private String codigoTransacao;
    public ResultadoPagamento(){ this(true, "TX-1"); }
    public ResultadoPagamento(boolean aprovado, String codigoTransacao){ this.aprovado=aprovado; this.codigoTransacao=codigoTransacao; }
    public boolean isAprovado(){ return aprovado; }
    public String getCodigoTransacao(){ return codigoTransacao; }
}
