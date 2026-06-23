package br.com.burgerflow.order.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstadoCanceladoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstadoCancelado", new EstadoCancelado().getClass().getSimpleName());
    }
}
