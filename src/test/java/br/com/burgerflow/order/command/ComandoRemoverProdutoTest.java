package br.com.burgerflow.order.command;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ComandoRemoverProdutoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ComandoRemoverProduto", new ComandoRemoverProduto().getClass().getSimpleName());
    }
}
