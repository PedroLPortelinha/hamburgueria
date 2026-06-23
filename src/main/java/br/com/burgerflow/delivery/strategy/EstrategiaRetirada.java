package br.com.burgerflow.delivery.strategy;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.delivery.*;
import br.com.burgerflow.order.state.*;
public class EstrategiaRetirada implements EstrategiaEntrega {
    public ResultadoEntrega entregar(Pedido pedido, PedidoEntrega pedidoEntrega){ pedido.alterarEstado(new EstadoSaiuEntrega()); pedido.alterarEstado(new EstadoEntregue()); return new ResultadoEntrega(true, "30 min", "EstrategiaRetirada"); }
    public double calcularTaxa(Pedido pedido, PedidoEntrega pedidoEntrega){ return 0.0 + pedidoEntrega.getDistanciaKm(); }
}
