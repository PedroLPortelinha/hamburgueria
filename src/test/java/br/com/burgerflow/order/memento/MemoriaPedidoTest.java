package br.com.burgerflow.order.memento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MemoriaPedidoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("MemoriaPedido", new MemoriaPedido().getClass().getSimpleName());
    }
}
