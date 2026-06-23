package br.com.burgerflow.order.command;

import br.com.burgerflow.delivery.strategy.*;
public class ComandoAlterarEntrega implements ComandoPedido {
    private CalculadoraEntrega calculadora; private EstrategiaEntrega nova; private EstrategiaEntrega anterior;
    public ComandoAlterarEntrega(){ this(new CalculadoraEntrega(), new EstrategiaRetirada()); }
    public ComandoAlterarEntrega(CalculadoraEntrega calculadora, EstrategiaEntrega nova){ this.calculadora=calculadora; this.nova=nova; }
    public void executar(){ anterior=calculadora.getEstrategia(); calculadora.setEstrategia(nova); }
    public void desfazer(){ calculadora.setEstrategia(anterior); }
}
