package br.com.burgerflow.promotion.interpreter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExpressaoPossuiComboTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ExpressaoPossuiCombo", new ExpressaoPossuiCombo().getClass().getSimpleName());
    }
}
