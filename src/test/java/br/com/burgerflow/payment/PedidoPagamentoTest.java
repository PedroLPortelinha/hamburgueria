package br.com.burgerflow.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoPagamentoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("PedidoPagamento", new PedidoPagamento().getClass().getSimpleName());
    }
}
