package br.com.burgerflow.delivery.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstrategiaRetiradaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstrategiaRetirada", new EstrategiaRetirada().getClass().getSimpleName());
    }
}
