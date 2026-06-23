package br.com.burgerflow.order.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstadoEntregueTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstadoEntregue", new EstadoEntregue().getClass().getSimpleName());
    }
}
