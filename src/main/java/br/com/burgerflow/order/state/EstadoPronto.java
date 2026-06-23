package br.com.burgerflow.order.state;

public class EstadoPronto extends EstadoBase {
    public String getNome(){ return "PRONTO"; }
    public void sairParaEntrega(br.com.burgerflow.model.Pedido pedido){ pedido.alterarEstado(new EstadoSaiuEntrega()); }
}
