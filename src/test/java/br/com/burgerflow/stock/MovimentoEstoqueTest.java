package br.com.burgerflow.stock;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MovimentoEstoqueTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("MovimentoEstoque", new MovimentoEstoque().getClass().getSimpleName());
    }
}
