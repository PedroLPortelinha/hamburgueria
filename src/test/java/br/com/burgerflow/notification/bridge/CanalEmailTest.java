package br.com.burgerflow.notification.bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CanalEmailTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CanalEmail", new CanalEmail().getClass().getSimpleName());
    }
}
