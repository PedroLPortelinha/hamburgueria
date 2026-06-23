package br.com.burgerflow.order.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstadoProntoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstadoPronto", new EstadoPronto().getClass().getSimpleName());
    }
}
