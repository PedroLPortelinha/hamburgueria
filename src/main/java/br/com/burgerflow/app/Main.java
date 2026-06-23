package br.com.burgerflow.app;

import br.com.burgerflow.facade.CentralAtendimentoFacade;
import br.com.burgerflow.model.*;
public class Main {
    public static void main(String[] args){
        CentralAtendimentoFacade facade = new CentralAtendimentoFacade();
        Pedido pedido = facade.executarFluxoCompleto(new Cliente("C1", "Pedro", "FIDELIDADE", "whatsapp"));
        pedido.getEstado().getNome();
    }
}
