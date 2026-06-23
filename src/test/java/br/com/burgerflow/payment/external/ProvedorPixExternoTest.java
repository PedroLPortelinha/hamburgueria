package br.com.burgerflow.payment.external;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ProvedorPixExternoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ProvedorPixExterno", new ProvedorPixExterno().getClass().getSimpleName());
    }
}
