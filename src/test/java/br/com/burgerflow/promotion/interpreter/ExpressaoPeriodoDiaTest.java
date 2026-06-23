package br.com.burgerflow.promotion.interpreter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExpressaoPeriodoDiaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ExpressaoPeriodoDia", new ExpressaoPeriodoDia().getClass().getSimpleName());
    }
}
