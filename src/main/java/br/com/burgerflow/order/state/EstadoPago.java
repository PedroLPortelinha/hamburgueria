package br.com.burgerflow.order.state;

public class EstadoPago extends EstadoBase {
    public String getNome(){ return "PAGO"; }
    public void iniciarPreparo(br.com.burgerflow.model.Pedido pedido){ pedido.alterarEstado(new EstadoPreparando()); }
}
