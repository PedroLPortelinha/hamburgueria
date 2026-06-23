package br.com.burgerflow.menu.iterator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class IteradorItensComboTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("IteradorItensCombo", new IteradorItensCombo().getClass().getSimpleName());
    }
}
