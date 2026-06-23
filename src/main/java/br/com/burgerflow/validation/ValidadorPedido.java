package br.com.burgerflow.validation;

import br.com.burgerflow.model.Pedido;
public abstract class ValidadorPedido {
    private ValidadorPedido proximo;
    public ValidadorPedido setProximo(ValidadorPedido proximo){ this.proximo=proximo; return proximo; }
    public boolean validar(Pedido pedido){ boolean atual = checar(pedido); return atual && (proximo == null || proximo.validar(pedido)); }
    protected abstract boolean checar(Pedido pedido);
}
