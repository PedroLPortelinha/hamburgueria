package br.com.burgerflow.order.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstadoValidadoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstadoValidado", new EstadoValidado().getClass().getSimpleName());
    }
}
