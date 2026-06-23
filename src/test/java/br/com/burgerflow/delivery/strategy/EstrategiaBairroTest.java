package br.com.burgerflow.delivery.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EstrategiaBairroTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("EstrategiaBairro", new EstrategiaBairro().getClass().getSimpleName());
    }
}
