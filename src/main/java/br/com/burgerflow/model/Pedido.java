package br.com.burgerflow.model;

import java.util.*;
import br.com.burgerflow.notification.observer.ObservadorPedido;
import br.com.burgerflow.order.state.EstadoPedido;
import br.com.burgerflow.order.state.EstadoRascunho;
public class Pedido {
    private String id;
    private Cliente cliente;
    private final List<ItemCardapio> itens = new ArrayList<>();
    private final List<ObservadorPedido> observadores = new ArrayList<>();
    private EstadoPedido estado = new EstadoRascunho();
    private double desconto;
    public Pedido(){ this(new Cliente()); }
    public Pedido(Cliente cliente){ this.id="PED-001"; this.cliente=cliente; }
    public String getId(){ return id; }
    public Cliente getCliente(){ return cliente; }
    public void adicionarItem(ItemCardapio item){ itens.add(item); notificarObservadores(); }
    public void removerItem(ItemCardapio item){ itens.remove(item); notificarObservadores(); }
    public List<ItemCardapio> getItens(){ return Collections.unmodifiableList(itens); }
    public double calcularSubtotal(){ return itens.stream().mapToDouble(ItemCardapio::getPreco).sum(); }
    public double calcularTotal(){ return Math.max(0.0, calcularSubtotal() - desconto); }
    public void aplicarDesconto(double valor){ this.desconto += valor; }
    public double getDesconto(){ return desconto; }
    public EstadoPedido getEstado(){ return estado; }
    public void alterarEstado(EstadoPedido novoEstado){ this.estado=novoEstado; notificarObservadores(); }
    public void anexarObservador(ObservadorPedido observador){ observadores.add(observador); }
    public void removerObservador(ObservadorPedido observador){ observadores.remove(observador); }
    public void notificarObservadores(){ for(ObservadorPedido obs: observadores){ obs.atualizar(this); } }
}
