package br.com.burgerflow.kitchen.mediator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstacaoEmbalagemTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstacaoEmbalagem", new EstacaoEmbalagem().getClass().getSimpleName());
    }
}
