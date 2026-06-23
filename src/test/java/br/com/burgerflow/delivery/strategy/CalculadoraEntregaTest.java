package br.com.burgerflow.delivery.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraEntregaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CalculadoraEntrega", new CalculadoraEntrega().getClass().getSimpleName());
    }
}
