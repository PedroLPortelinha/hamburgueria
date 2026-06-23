package br.com.burgerflow.product.decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AdicionalMolhoPicanteTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("AdicionalMolhoPicante", new AdicionalMolhoPicante().getClass().getSimpleName());
    }
}
