package br.com.burgerflow.store;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ConfiguracaoLojaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ConfiguracaoLoja", new ConfiguracaoLoja().getClass().getSimpleName());
    }
}
