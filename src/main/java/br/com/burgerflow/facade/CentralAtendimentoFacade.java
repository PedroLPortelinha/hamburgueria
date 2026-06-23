package br.com.burgerflow.facade;

import br.com.burgerflow.model.*;
import br.com.burgerflow.menu.access.*;
import br.com.burgerflow.order.builder.ConstrutorPedido;
import br.com.burgerflow.validation.*;
import br.com.burgerflow.promotion.chain.*;
import br.com.burgerflow.payment.*;
import br.com.burgerflow.kitchen.mediator.*;
import br.com.burgerflow.stock.visitor.*;
import br.com.burgerflow.delivery.*;
import br.com.burgerflow.delivery.strategy.*;

public class CentralAtendimentoFacade {
    private final AcessoCardapio cardapio;
    private final ConstrutorPedido construtor;
    private final ValidadorPedido validadores;
    private final CalculadorDesconto descontos;
    private final GatewayPagamento pagamento;
    private final MediadorCozinha cozinha;
    private final VisitanteConsumoEstoque visitanteEstoque;
    private final EstrategiaEntrega entrega;
    public CentralAtendimentoFacade(){
        this.cardapio = new CardapioDigitalProxy();
        this.construtor = new ConstrutorPedido();
        this.validadores = criarValidadores();
        this.descontos = criarDescontos();
        this.pagamento = new AdaptadorPix();
        this.cozinha = new CoordenadorCozinha();
        this.visitanteEstoque = new VisitanteConsumoEstoque();
        this.entrega = new EstrategiaMoto();
    }
    private ValidadorPedido criarValidadores(){ ValidadorPedido g=new ValidadorGarcom(); g.setProximo(new ValidadorCaixa()).setProximo(new ValidadorCozinha()).setProximo(new ValidadorGerente()); return g; }
    private CalculadorDesconto criarDescontos(){ CalculadorDesconto c=new DescontoCupom(); c.setProximo(new DescontoFidelidade()).setProximo(new DescontoHappyHour()).setProximo(new DescontoCombo()); return c; }
    public Pedido iniciarPedido(Cliente cliente){ return construtor.paraCliente(cliente).build(); }
    public void adicionarItemAoPedido(Pedido pedido, String codigo){ ItemCardapio item = cardapio.buscarItemPorCodigo(codigo); pedido.adicionarItem(item == null ? new Hamburguer() : item); }
    public boolean validarPedido(Pedido pedido){ return validadores.validar(pedido); }
    public double calcularDesconto(Pedido pedido){ double finalValor = descontos.aplicar(pedido, pedido.calcularSubtotal()); double desconto = pedido.calcularSubtotal() - finalValor; pedido.aplicarDesconto(desconto); return desconto; }
    public ResultadoPagamento processarPagamento(Pedido pedido){ ResultadoPagamento r = pagamento.pagar(new PedidoPagamento(pedido.getId(), pedido.calcularTotal(), pedido.getCliente().getId())); if(r.isAprovado()) pedido.getEstado().pagar(pedido); return r; }
    public void enviarParaCozinha(Pedido pedido){ cozinha.receberPedidoPago(pedido); }
    public boolean atualizarEstoque(Pedido pedido){ visitanteEstoque.reiniciar(); for(ItemCardapio item: pedido.getItens()){ item.accept(visitanteEstoque); } return visitanteEstoque.isEstoqueDisponivel(); }
    public ResultadoEntrega realizarEntrega(Pedido pedido){ return entrega.entregar(pedido, new PedidoEntrega()); }
    public Pedido executarFluxoCompleto(Cliente cliente){ Pedido pedido=iniciarPedido(cliente); adicionarItemAoPedido(pedido, "BURGER"); validarPedido(pedido); calcularDesconto(pedido); processarPagamento(pedido); enviarParaCozinha(pedido); atualizarEstoque(pedido); realizarEntrega(pedido); return pedido; }
}
