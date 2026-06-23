package br.com.burgerflow.order.builder;

import br.com.burgerflow.model.*;
import br.com.burgerflow.menu.factory.abstractfactory.FabricaFamiliaCombo;
public class DiretorMontagemPedido {
    private final ConstrutorPedido construtorPedido = new ConstrutorPedido();
    public Pedido criarPedidoCombo(Cliente cliente, FabricaFamiliaCombo fabrica){ return construtorPedido.paraCliente(cliente).comItem(fabrica.criarComboCompleto()).build(); }
    public Pedido criarPedidoPersonalizado(Cliente cliente){ return new ConstrutorPedido().paraCliente(cliente).build(); }
}
