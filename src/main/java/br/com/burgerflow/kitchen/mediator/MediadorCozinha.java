package br.com.burgerflow.kitchen.mediator;

import br.com.burgerflow.model.Pedido;
public interface MediadorCozinha { void receberPedidoPago(Pedido pedido); void notificarEstacaoFinalizada(EstacaoCozinha estacao, Pedido pedido); }
