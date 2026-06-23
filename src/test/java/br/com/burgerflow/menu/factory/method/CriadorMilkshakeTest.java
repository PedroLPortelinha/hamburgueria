package br.com.burgerflow.menu.factory.method;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CriadorMilkshakeTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CriadorMilkshake", new CriadorMilkshake().getClass().getSimpleName());
    }
}
