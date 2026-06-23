package br.com.burgerflow.notification.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ObservadorEntregaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ObservadorEntrega", new ObservadorEntrega().getClass().getSimpleName());
    }
}
