package br.com.burgerflow.order.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstadoRascunhoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstadoRascunho", new EstadoRascunho().getClass().getSimpleName());
    }
}
