package br.com.burgerflow.order.state;

import br.com.burgerflow.model.Pedido;
public interface EstadoPedido {
    String getNome();
    void validar(Pedido pedido);
    void pagar(Pedido pedido);
    void iniciarPreparo(Pedido pedido);
    void marcarPronto(Pedido pedido);
    void sairParaEntrega(Pedido pedido);
    void finalizar(Pedido pedido);
    void cancelar(Pedido pedido);
}
