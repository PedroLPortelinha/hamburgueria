package br.com.burgerflow.kitchen.mediator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstacaoFrituraTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstacaoFritura", new EstacaoFritura().getClass().getSimpleName());
    }
}
