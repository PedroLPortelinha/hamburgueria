package br.com.burgerflow.order.builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RascunhoPedidoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("RascunhoPedido", new RascunhoPedido().getClass().getSimpleName());
    }
}
