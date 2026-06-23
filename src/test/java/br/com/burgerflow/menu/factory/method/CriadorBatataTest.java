package br.com.burgerflow.menu.factory.method;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CriadorBatataTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CriadorBatata", new CriadorBatata().getClass().getSimpleName());
    }
}
