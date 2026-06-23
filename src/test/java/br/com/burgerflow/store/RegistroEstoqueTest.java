package br.com.burgerflow.store;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistroEstoqueTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("RegistroEstoque", new RegistroEstoque().getClass().getSimpleName());
    }
}
