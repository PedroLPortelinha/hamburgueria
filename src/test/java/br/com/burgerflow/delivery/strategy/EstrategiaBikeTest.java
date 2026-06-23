package br.com.burgerflow.delivery.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstrategiaBikeTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstrategiaBike", new EstrategiaBike().getClass().getSimpleName());
    }
}
