package br.com.burgerflow.validation;

import br.com.burgerflow.model.Pedido;
public class ValidadorCaixa extends ValidadorPedido {
    protected boolean checar(Pedido pedido){ return pedido.calcularTotal() >= 0.0; }
}
