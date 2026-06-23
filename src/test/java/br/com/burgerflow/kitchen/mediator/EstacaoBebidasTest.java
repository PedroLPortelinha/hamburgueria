package br.com.burgerflow.kitchen.mediator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstacaoBebidasTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstacaoBebidas", new EstacaoBebidas().getClass().getSimpleName());
    }
}
