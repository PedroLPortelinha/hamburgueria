package br.com.burgerflow.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ResultadoPagamentoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ResultadoPagamento", new ResultadoPagamento().getClass().getSimpleName());
    }
}
