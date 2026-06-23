package br.com.burgerflow.payment.external;

public class MaquininhaCartaoExterna {
    public String autorizar(double valor){ return "APROVADO-" + valor; }
}
