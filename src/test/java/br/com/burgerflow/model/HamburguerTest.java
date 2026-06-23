package br.com.burgerflow.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HamburguerTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("Hamburguer", new Hamburguer().getClass().getSimpleName());
    }
}
