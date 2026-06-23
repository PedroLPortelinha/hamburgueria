package br.com.burgerflow.delivery;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ResultadoEntregaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ResultadoEntrega", new ResultadoEntrega().getClass().getSimpleName());
    }
}
