package br.com.burgerflow.promotion.chain;

import br.com.burgerflow.model.Pedido;
public abstract class CalculadorDesconto {
    private CalculadorDesconto proximo;
    public CalculadorDesconto setProximo(CalculadorDesconto proximo){ this.proximo=proximo; return proximo; }
    public double aplicar(Pedido pedido, double valorAtual){ double valor = calcular(pedido, valorAtual); return proximo == null ? valor : proximo.aplicar(pedido, valor); }
    protected abstract double calcular(Pedido pedido, double valorAtual);
}
