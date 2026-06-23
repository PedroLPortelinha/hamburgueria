package br.com.burgerflow.kitchen.template;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PreparoPremiumTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("PreparoPremium", new PreparoPremium().getClass().getSimpleName());
    }
}
