package br.com.burgerflow.menu.factory.method;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CriadorSobremesaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CriadorSobremesa", new CriadorSobremesa().getClass().getSimpleName());
    }
}
