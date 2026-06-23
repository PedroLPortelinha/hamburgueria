package br.com.burgerflow.payment;

public class PedidoPagamento {
    private String pedidoId; private double valor; private String clienteId;
    public PedidoPagamento(){ this("PED-001", 1.0, "C1"); }
    public PedidoPagamento(String pedidoId, double valor, String clienteId){ this.pedidoId=pedidoId; this.valor=valor; this.clienteId=clienteId; }
    public String getPedidoId(){ return pedidoId; }
    public double getValor(){ return valor; }
    public String getClienteId(){ return clienteId; }
}
