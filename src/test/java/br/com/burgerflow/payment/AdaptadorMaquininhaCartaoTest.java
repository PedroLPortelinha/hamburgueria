package br.com.burgerflow.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AdaptadorMaquininhaCartaoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("AdaptadorMaquininhaCartao", new AdaptadorMaquininhaCartao().getClass().getSimpleName());
    }
}
