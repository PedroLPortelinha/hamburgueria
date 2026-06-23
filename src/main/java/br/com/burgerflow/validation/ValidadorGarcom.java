package br.com.burgerflow.validation;

import br.com.burgerflow.model.Pedido;
public class ValidadorGarcom extends ValidadorPedido {
    protected boolean checar(Pedido pedido){ return pedido != null; }
}
