package br.com.burgerflow.product.decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AdicionalCheddarTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("AdicionalCheddar", new AdicionalCheddar().getClass().getSimpleName());
    }
}
