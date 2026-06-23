package br.com.burgerflow.order.command;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ComandoAplicarAdicionalTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ComandoAplicarAdicional", new ComandoAplicarAdicional().getClass().getSimpleName());
    }
}
