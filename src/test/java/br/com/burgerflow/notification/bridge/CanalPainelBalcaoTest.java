package br.com.burgerflow.notification.bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CanalPainelBalcaoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CanalPainelBalcao", new CanalPainelBalcao().getClass().getSimpleName());
    }
}
