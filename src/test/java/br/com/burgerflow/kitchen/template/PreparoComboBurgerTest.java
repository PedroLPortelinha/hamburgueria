package br.com.burgerflow.kitchen.template;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PreparoComboBurgerTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("PreparoComboBurger", new PreparoComboBurger().getClass().getSimpleName());
    }
}
