package br.com.burgerflow.notification.observer;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.notification.bridge.MensagemStatusPedido;
public class ObservadorPainelCozinha implements ObservadorPedido {
    private String ultimaMensagem = "";
    public void atualizar(Pedido pedido){ ultimaMensagem = new MensagemStatusPedido().montarConteudo(pedido); }
    public String getUltimaMensagem(){ return ultimaMensagem; }
}
