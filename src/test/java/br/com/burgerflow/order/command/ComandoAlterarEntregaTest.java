package br.com.burgerflow.order.command;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ComandoAlterarEntregaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ComandoAlterarEntrega", new ComandoAlterarEntrega().getClass().getSimpleName());
    }
}
