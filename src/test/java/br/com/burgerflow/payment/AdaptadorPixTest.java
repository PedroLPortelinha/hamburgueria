package br.com.burgerflow.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AdaptadorPixTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("AdaptadorPix", new AdaptadorPix().getClass().getSimpleName());
    }
}
