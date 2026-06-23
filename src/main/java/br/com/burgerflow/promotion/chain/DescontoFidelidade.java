package br.com.burgerflow.promotion.chain;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.promotion.interpreter.ExpressaoPromocao;
public class DescontoFidelidade extends CalculadorDesconto {
    private final ExpressaoPromocao regra;
    public DescontoFidelidade(){ this(new br.com.burgerflow.promotion.interpreter.ExpressaoCategoriaCliente("FIDELIDADE")); }
    public DescontoFidelidade(ExpressaoPromocao regra){ this.regra=regra; }
    protected double calcular(Pedido pedido, double valorAtual){ return regra.interpretar(pedido) ? Math.max(0.0, valorAtual - 3.0) : valorAtual; }
}
