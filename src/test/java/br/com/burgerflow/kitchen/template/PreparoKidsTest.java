package br.com.burgerflow.kitchen.template;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PreparoKidsTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("PreparoKids", new PreparoKids().getClass().getSimpleName());
    }
}
