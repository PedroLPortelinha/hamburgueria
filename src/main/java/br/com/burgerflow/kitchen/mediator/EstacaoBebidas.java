package br.com.burgerflow.kitchen.mediator;

import br.com.burgerflow.model.Pedido;
public class EstacaoBebidas extends EstacaoCozinha {
    public EstacaoBebidas(){ }
    public EstacaoBebidas(MediadorCozinha mediador){ super(mediador); }
    public void preparar(Pedido pedido){ if(mediador != null) mediador.notificarEstacaoFinalizada(this, pedido); }
}
