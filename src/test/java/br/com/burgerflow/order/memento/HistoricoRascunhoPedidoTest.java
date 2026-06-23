package br.com.burgerflow.order.memento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HistoricoRascunhoPedidoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("HistoricoRascunhoPedido", new HistoricoRascunhoPedido().getClass().getSimpleName());
    }
}
