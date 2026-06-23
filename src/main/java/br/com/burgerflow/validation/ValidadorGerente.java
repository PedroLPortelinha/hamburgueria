package br.com.burgerflow.validation;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.order.state.EstadoValidado;
public class ValidadorGerente extends ValidadorPedido {
    protected boolean checar(Pedido pedido){ pedido.alterarEstado(new EstadoValidado()); return true; }
}
