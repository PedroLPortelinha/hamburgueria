package br.com.burgerflow.notification.observer;

import br.com.burgerflow.model.Pedido;
public interface ObservadorPedido { void atualizar(Pedido pedido); String getUltimaMensagem(); }
