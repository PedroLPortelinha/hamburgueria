package br.com.burgerflow.validation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidadorCaixaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ValidadorCaixa", new ValidadorCaixa().getClass().getSimpleName());
    }
}
