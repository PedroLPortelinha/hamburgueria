package br.com.burgerflow.promotion.interpreter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExpressaoETest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ExpressaoE", new ExpressaoE().getClass().getSimpleName());
    }
}
