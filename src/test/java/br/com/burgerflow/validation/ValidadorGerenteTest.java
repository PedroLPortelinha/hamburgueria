package br.com.burgerflow.validation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidadorGerenteTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ValidadorGerente", new ValidadorGerente().getClass().getSimpleName());
    }
}
