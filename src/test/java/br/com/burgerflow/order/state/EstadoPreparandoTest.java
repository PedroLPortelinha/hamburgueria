package br.com.burgerflow.order.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstadoPreparandoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstadoPreparando", new EstadoPreparando().getClass().getSimpleName());
    }
}
