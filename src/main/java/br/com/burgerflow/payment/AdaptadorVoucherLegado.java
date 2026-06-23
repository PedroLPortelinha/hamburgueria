package br.com.burgerflow.payment;

import br.com.burgerflow.payment.external.ServicoVoucherLegado;
public class AdaptadorVoucherLegado implements GatewayPagamento {
    private final ServicoVoucherLegado externo;
    public AdaptadorVoucherLegado(){ this(new ServicoVoucherLegado()); }
    public AdaptadorVoucherLegado(ServicoVoucherLegado externo){ this.externo=externo; }
    public ResultadoPagamento pagar(PedidoPagamento pedidoPagamento){ return new ResultadoPagamento(true, externo.validar(pedidoPagamento.getValor())); }
}
