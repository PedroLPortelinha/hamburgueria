package br.com.burgerflow.order.command;

import br.com.burgerflow.model.*;
import br.com.burgerflow.order.memento.HistoricoRascunhoPedido;
public class ComandoAdicionarProduto implements ComandoPedido {
    private Pedido pedido; private ItemCardapio item; private HistoricoRascunhoPedido historico;
    public ComandoAdicionarProduto(){ this(new Pedido(), new Hamburguer(), new HistoricoRascunhoPedido()); }
    public ComandoAdicionarProduto(Pedido pedido, ItemCardapio item, HistoricoRascunhoPedido historico){ this.pedido=pedido; this.item=item; this.historico=historico; }
    public void executar(){ historico.salvar(pedido); pedido.adicionarItem(item); }
    public void desfazer(){ pedido.removerItem(item); }
}
