package br.com.burgerflow.order.state;

public class EstadoValidado extends EstadoBase {
    public String getNome(){ return "VALIDADO"; }
    public void pagar(br.com.burgerflow.model.Pedido pedido){ pedido.alterarEstado(new EstadoPago()); }
}
