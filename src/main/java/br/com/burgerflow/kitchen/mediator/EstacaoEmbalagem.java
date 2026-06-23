package br.com.burgerflow.kitchen.mediator;

import br.com.burgerflow.model.Pedido;
public class EstacaoEmbalagem extends EstacaoCozinha {
    public EstacaoEmbalagem(){ }
    public EstacaoEmbalagem(MediadorCozinha mediador){ super(mediador); }
    public void preparar(Pedido pedido){ if(mediador != null) mediador.notificarEstacaoFinalizada(this, pedido); }
}
