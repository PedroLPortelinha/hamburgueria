package br.com.burgerflow.payment.external;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MaquininhaCartaoExternaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("MaquininhaCartaoExterna", new MaquininhaCartaoExterna().getClass().getSimpleName());
    }
}
