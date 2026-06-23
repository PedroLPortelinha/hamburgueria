package br.com.burgerflow.promotion.interpreter;

import br.com.burgerflow.model.Pedido;
public class ExpressaoCategoriaCliente implements ExpressaoPromocao {
    private String categoria;
    public ExpressaoCategoriaCliente(){ this("FIDELIDADE"); }
    public ExpressaoCategoriaCliente(String categoria){ this.categoria=categoria; }
    public boolean interpretar(Pedido pedido){ return categoria.equals(pedido.getCliente().getCategoria()); }
}
