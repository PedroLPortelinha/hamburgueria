package br.com.burgerflow.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("Pedido", new Pedido().getClass().getSimpleName());
    }
}
