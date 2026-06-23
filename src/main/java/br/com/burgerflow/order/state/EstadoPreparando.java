package br.com.burgerflow.order.state;

public class EstadoPreparando extends EstadoBase {
    public String getNome(){ return "PREPARANDO"; }
    public void marcarPronto(br.com.burgerflow.model.Pedido pedido){ pedido.alterarEstado(new EstadoPronto()); }
}
