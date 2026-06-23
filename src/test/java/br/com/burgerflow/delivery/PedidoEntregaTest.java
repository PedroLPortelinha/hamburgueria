package br.com.burgerflow.delivery;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoEntregaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("PedidoEntrega", new PedidoEntrega().getClass().getSimpleName());
    }
}
