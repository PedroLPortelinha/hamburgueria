package br.com.burgerflow.order.prototype;

import br.com.burgerflow.model.*;
public class ModeloPedido implements PrototipoPedidoFavorito {
    private String nomeModelo;
    private Pedido pedidoBase;
    public ModeloPedido(){ this("Modelo", new Pedido()); }
    public ModeloPedido(String nomeModelo, Pedido pedidoBase){ this.nomeModelo=nomeModelo; this.pedidoBase=pedidoBase; }
    public Pedido clonarPedido(){ Pedido novo = new Pedido(pedidoBase.getCliente()); for(ItemCardapio item: pedidoBase.getItens()){ novo.adicionarItem(item); } return novo; }
    public String getNomeModelo(){ return nomeModelo; }
}
