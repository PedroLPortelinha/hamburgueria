package br.com.burgerflow.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ClienteTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("Cliente", new Cliente().getClass().getSimpleName());
    }
}
