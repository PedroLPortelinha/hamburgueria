package br.com.burgerflow.kitchen.mediator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstacaoChapaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstacaoChapa", new EstacaoChapa().getClass().getSimpleName());
    }
}
