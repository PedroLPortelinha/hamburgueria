package br.com.burgerflow.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("Main", new Main().getClass().getSimpleName());
    }
}
