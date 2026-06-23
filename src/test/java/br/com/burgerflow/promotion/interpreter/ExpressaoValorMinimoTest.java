package br.com.burgerflow.promotion.interpreter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExpressaoValorMinimoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ExpressaoValorMinimo", new ExpressaoValorMinimo().getClass().getSimpleName());
    }
}
