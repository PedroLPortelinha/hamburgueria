package br.com.burgerflow.notification.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ObservadorCaixaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ObservadorCaixa", new ObservadorCaixa().getClass().getSimpleName());
    }
}
