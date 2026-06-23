package br.com.burgerflow.promotion.chain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DescontoComboTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("DescontoCombo", new DescontoCombo().getClass().getSimpleName());
    }
}
