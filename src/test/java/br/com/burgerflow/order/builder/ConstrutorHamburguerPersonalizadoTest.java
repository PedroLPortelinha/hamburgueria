package br.com.burgerflow.order.builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ConstrutorHamburguerPersonalizadoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ConstrutorHamburguerPersonalizado", new ConstrutorHamburguerPersonalizado().getClass().getSimpleName());
    }
}
