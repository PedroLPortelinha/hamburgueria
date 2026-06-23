package br.com.burgerflow.model;

import br.com.burgerflow.stock.visitor.VisitanteItem;
public interface ItemCardapio {
    String getCodigo();
    String getNome();
    double getPreco();
    void accept(VisitanteItem visitante);
}
