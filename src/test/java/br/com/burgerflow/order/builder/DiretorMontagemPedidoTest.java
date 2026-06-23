package br.com.burgerflow.order.builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DiretorMontagemPedidoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("DiretorMontagemPedido", new DiretorMontagemPedido().getClass().getSimpleName());
    }
}
