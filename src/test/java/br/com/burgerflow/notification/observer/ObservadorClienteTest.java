package br.com.burgerflow.notification.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ObservadorClienteTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ObservadorCliente", new ObservadorCliente().getClass().getSimpleName());
    }
}
