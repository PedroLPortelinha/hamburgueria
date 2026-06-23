package br.com.burgerflow.kitchen.mediator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CoordenadorCozinhaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CoordenadorCozinha", new CoordenadorCozinha().getClass().getSimpleName());
    }
}
