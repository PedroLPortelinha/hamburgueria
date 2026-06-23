package br.com.burgerflow.kitchen.mediator;

import br.com.burgerflow.model.Pedido;
public class EstacaoFritura extends EstacaoCozinha {
    public EstacaoFritura(){ }
    public EstacaoFritura(MediadorCozinha mediador){ super(mediador); }
    public void preparar(Pedido pedido){ if(mediador != null) mediador.notificarEstacaoFinalizada(this, pedido); }
}
