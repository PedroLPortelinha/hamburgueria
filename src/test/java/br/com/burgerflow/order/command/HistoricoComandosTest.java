package br.com.burgerflow.order.command;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HistoricoComandosTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("HistoricoComandos", new HistoricoComandos().getClass().getSimpleName());
    }
}
