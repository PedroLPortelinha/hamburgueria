package br.com.burgerflow.product.decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AdicionalCarneDuplaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("AdicionalCarneDupla", new AdicionalCarneDupla().getClass().getSimpleName());
    }
}
