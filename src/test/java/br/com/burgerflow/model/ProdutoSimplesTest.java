package br.com.burgerflow.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ProdutoSimplesTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ProdutoSimples", new ProdutoSimples().getClass().getSimpleName());
    }
}
