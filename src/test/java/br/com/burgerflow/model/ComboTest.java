package br.com.burgerflow.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ComboTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("Combo", new Combo().getClass().getSimpleName());
    }
}
