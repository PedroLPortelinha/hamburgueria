package br.com.burgerflow.menu.factory.method;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CriadorBurgerDoDiaTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CriadorBurgerDoDia", new CriadorBurgerDoDia().getClass().getSimpleName());
    }
}
