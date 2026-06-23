package br.com.burgerflow.order.state;

public class EstadoSaiuEntrega extends EstadoBase {
    public String getNome(){ return "SAIU_ENTREGA"; }
    public void finalizar(br.com.burgerflow.model.Pedido pedido){ pedido.alterarEstado(new EstadoEntregue()); }
}
