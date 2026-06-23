package br.com.burgerflow.delivery.strategy;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.delivery.PedidoEntrega;
public class CalculadoraEntrega {
    private EstrategiaEntrega estrategia;
    public CalculadoraEntrega(){ this(new EstrategiaRetirada()); }
    public CalculadoraEntrega(EstrategiaEntrega estrategia){ this.estrategia=estrategia; }
    public void setEstrategia(EstrategiaEntrega estrategia){ this.estrategia=estrategia; }
    public EstrategiaEntrega getEstrategia(){ return estrategia; }
    public double calcular(Pedido pedido, PedidoEntrega pedidoEntrega){ return estrategia.calcularTaxa(pedido, pedidoEntrega); }
}
