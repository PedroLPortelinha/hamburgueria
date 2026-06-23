package br.com.burgerflow.order.command;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ComandoAdicionarProdutoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ComandoAdicionarProduto", new ComandoAdicionarProduto().getClass().getSimpleName());
    }
}
