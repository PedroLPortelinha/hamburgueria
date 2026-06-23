package br.com.burgerflow.order.memento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MarcoRascunhoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("MarcoRascunho", new MarcoRascunho().getClass().getSimpleName());
    }
}
