package br.com.burgerflow.menu.access;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CardapioDigitalProxyTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CardapioDigitalProxy", new CardapioDigitalProxy().getClass().getSimpleName());
    }
}
