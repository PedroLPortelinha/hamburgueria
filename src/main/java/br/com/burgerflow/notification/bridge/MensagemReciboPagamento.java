package br.com.burgerflow.notification.bridge;

import br.com.burgerflow.model.Pedido;
public class MensagemReciboPagamento extends MensagemNotificacao {
    public MensagemReciboPagamento(){ super(); }
    public MensagemReciboPagamento(CanalNotificacao canal){ super(canal); }
    public String montarConteudo(Pedido pedido){ return "Recibo " + pedido.getId() + " total " + pedido.calcularTotal(); }
}
