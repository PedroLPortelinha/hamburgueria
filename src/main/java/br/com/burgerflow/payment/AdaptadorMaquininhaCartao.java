package br.com.burgerflow.payment;

import br.com.burgerflow.payment.external.MaquininhaCartaoExterna;
public class AdaptadorMaquininhaCartao implements GatewayPagamento {
    private final MaquininhaCartaoExterna externo;
    public AdaptadorMaquininhaCartao(){ this(new MaquininhaCartaoExterna()); }
    public AdaptadorMaquininhaCartao(MaquininhaCartaoExterna externo){ this.externo=externo; }
    public ResultadoPagamento pagar(PedidoPagamento pedidoPagamento){ return new ResultadoPagamento(true, externo.autorizar(pedidoPagamento.getValor())); }
}
