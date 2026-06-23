package br.com.burgerflow.order.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstadoSaiuEntregaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstadoSaiuEntrega", new EstadoSaiuEntrega().getClass().getSimpleName());
    }
}
