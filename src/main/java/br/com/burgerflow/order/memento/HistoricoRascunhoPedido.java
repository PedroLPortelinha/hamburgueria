package br.com.burgerflow.order.memento;

import java.util.*;
import br.com.burgerflow.model.Pedido;
public class HistoricoRascunhoPedido {
    private final Deque<MemoriaPedido> memorias = new ArrayDeque<>();
    public void salvar(Pedido pedido){ memorias.push(new MemoriaPedido(pedido)); }
    public Pedido restaurarUltimo(){ return memorias.isEmpty() ? new Pedido() : memorias.pop().getSnapshot(); }
    public int tamanho(){ return memorias.size(); }
}
