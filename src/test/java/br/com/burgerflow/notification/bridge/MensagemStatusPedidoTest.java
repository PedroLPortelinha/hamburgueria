package br.com.burgerflow.notification.bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MensagemStatusPedidoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("MensagemStatusPedido", new MensagemStatusPedido().getClass().getSimpleName());
    }
}
