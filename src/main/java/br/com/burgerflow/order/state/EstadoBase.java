package br.com.burgerflow.order.state;

import br.com.burgerflow.model.Pedido;
public abstract class EstadoBase implements EstadoPedido {
    public void validar(Pedido pedido){ }
    public void pagar(Pedido pedido){ }
    public void iniciarPreparo(Pedido pedido){ }
    public void marcarPronto(Pedido pedido){ }
    public void sairParaEntrega(Pedido pedido){ }
    public void finalizar(Pedido pedido){ }
    public void cancelar(Pedido pedido){ pedido.alterarEstado(new EstadoCancelado()); }
}
