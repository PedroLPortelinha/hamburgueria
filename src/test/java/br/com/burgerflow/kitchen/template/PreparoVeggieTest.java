package br.com.burgerflow.kitchen.template;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PreparoVeggieTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("PreparoVeggie", new PreparoVeggie().getClass().getSimpleName());
    }
}
