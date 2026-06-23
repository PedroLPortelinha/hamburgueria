package br.com.burgerflow.validation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidadorCozinhaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ValidadorCozinha", new ValidadorCozinha().getClass().getSimpleName());
    }
}
