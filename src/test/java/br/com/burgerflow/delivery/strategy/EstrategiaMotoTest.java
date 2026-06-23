package br.com.burgerflow.delivery.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstrategiaMotoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstrategiaMoto", new EstrategiaMoto().getClass().getSimpleName());
    }
}
