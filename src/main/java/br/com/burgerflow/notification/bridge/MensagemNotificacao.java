package br.com.burgerflow.notification.bridge;

import br.com.burgerflow.model.Pedido;
public abstract class MensagemNotificacao {
    protected CanalNotificacao canal;
    protected MensagemNotificacao(){ this(new CanalEmail()); }
    protected MensagemNotificacao(CanalNotificacao canal){ this.canal=canal; }
    public abstract String montarConteudo(Pedido pedido);
    public void enviar(Pedido pedido, String destino){ canal.enviar(destino, montarConteudo(pedido)); }
    public String ultimoConteudo(){ return canal.ultimoConteudo(); }
}
