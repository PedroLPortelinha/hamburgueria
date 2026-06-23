package br.com.burgerflow.notification.observer;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.notification.bridge.MensagemReciboPagamento;
public class ObservadorCaixa implements ObservadorPedido {
    private String ultimaMensagem = "";
    public void atualizar(Pedido pedido){ ultimaMensagem = new MensagemReciboPagamento().montarConteudo(pedido); }
    public String getUltimaMensagem(){ return ultimaMensagem; }
}
