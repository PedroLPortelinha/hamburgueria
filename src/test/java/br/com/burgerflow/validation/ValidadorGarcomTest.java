package br.com.burgerflow.validation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidadorGarcomTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ValidadorGarcom", new ValidadorGarcom().getClass().getSimpleName());
    }
}
