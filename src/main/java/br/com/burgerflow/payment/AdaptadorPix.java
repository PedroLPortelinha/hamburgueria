package br.com.burgerflow.payment;

import br.com.burgerflow.payment.external.ProvedorPixExterno;
public class AdaptadorPix implements GatewayPagamento {
    private final ProvedorPixExterno externo;
    public AdaptadorPix(){ this(new ProvedorPixExterno()); }
    public AdaptadorPix(ProvedorPixExterno externo){ this.externo=externo; }
    public ResultadoPagamento pagar(PedidoPagamento pedidoPagamento){ return new ResultadoPagamento(true, externo.cobrar(pedidoPagamento.getValor())); }
}
