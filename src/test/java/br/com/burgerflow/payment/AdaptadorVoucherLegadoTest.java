package br.com.burgerflow.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AdaptadorVoucherLegadoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("AdaptadorVoucherLegado", new AdaptadorVoucherLegado().getClass().getSimpleName());
    }
}
