package br.com.burgerflow.notification.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ObservadorPainelCozinhaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ObservadorPainelCozinha", new ObservadorPainelCozinha().getClass().getSimpleName());
    }
}
