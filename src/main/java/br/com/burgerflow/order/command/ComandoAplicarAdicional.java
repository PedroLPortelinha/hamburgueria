package br.com.burgerflow.order.command;

import br.com.burgerflow.model.*;
import br.com.burgerflow.product.decorator.AdicionalCheddar;
import br.com.burgerflow.order.memento.HistoricoRascunhoPedido;
public class ComandoAplicarAdicional implements ComandoPedido {
    private Pedido pedido; private ItemCardapio original; private ItemCardapio decorado; private HistoricoRascunhoPedido historico;
    public ComandoAplicarAdicional(){ this(new Pedido(), new Hamburguer(), new HistoricoRascunhoPedido()); }
    public ComandoAplicarAdicional(Pedido pedido, ItemCardapio original, HistoricoRascunhoPedido historico){ this.pedido=pedido; this.original=original; this.decorado=new AdicionalCheddar(original); this.historico=historico; }
    public void executar(){ historico.salvar(pedido); pedido.removerItem(original); pedido.adicionarItem(decorado); }
    public void desfazer(){ pedido.removerItem(decorado); pedido.adicionarItem(original); }
}
