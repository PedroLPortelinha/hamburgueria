package br.com.burgerflow.notification.bridge;

import br.com.burgerflow.model.Pedido;
public class MensagemStatusPedido extends MensagemNotificacao {
    public MensagemStatusPedido(){ super(); }
    public MensagemStatusPedido(CanalNotificacao canal){ super(canal); }
    public String montarConteudo(Pedido pedido){ return "Pedido " + pedido.getId() + " está " + pedido.getEstado().getNome(); }
}
