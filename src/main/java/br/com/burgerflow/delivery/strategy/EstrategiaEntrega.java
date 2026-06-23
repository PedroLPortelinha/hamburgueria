package br.com.burgerflow.delivery.strategy;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.delivery.*;
public interface EstrategiaEntrega { ResultadoEntrega entregar(Pedido pedido, PedidoEntrega pedidoEntrega); double calcularTaxa(Pedido pedido, PedidoEntrega pedidoEntrega); }
