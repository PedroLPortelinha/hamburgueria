package br.com.burgerflow.product.decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AdicionalBaconTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("AdicionalBacon", new AdicionalBacon().getClass().getSimpleName());
    }
}
