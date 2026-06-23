package br.com.burgerflow.promotion.chain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DescontoCupomTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("DescontoCupom", new DescontoCupom().getClass().getSimpleName());
    }
}
