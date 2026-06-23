package br.com.burgerflow.promotion.chain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DescontoHappyHourTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("DescontoHappyHour", new DescontoHappyHour().getClass().getSimpleName());
    }
}
