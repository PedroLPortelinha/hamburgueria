package br.com.burgerflow.notification.bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MensagemReciboPagamentoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("MensagemReciboPagamento", new MensagemReciboPagamento().getClass().getSimpleName());
    }
}
