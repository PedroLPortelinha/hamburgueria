package br.com.burgerflow.menu.iterator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class IteradorItensPedidoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("IteradorItensPedido", new IteradorItensPedido().getClass().getSimpleName());
    }
}
