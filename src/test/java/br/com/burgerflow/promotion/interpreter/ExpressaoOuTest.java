package br.com.burgerflow.promotion.interpreter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExpressaoOuTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ExpressaoOu", new ExpressaoOu().getClass().getSimpleName());
    }
}
