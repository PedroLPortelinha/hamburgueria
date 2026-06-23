package br.com.burgerflow.order.state;

public class EstadoRascunho extends EstadoBase {
    public String getNome(){ return "RASCUNHO"; }
    public void validar(br.com.burgerflow.model.Pedido pedido){ pedido.alterarEstado(new EstadoValidado()); }
}
