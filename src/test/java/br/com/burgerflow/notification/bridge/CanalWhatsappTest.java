package br.com.burgerflow.notification.bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CanalWhatsappTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CanalWhatsapp", new CanalWhatsapp().getClass().getSimpleName());
    }
}
