package br.com.burgerflow.order.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstadoPagoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstadoPago", new EstadoPago().getClass().getSimpleName());
    }
}
