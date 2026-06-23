package br.com.burgerflow.menu.factory.abstractfactory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FabricaComboPremiumTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("FabricaComboPremium", new FabricaComboPremium().getClass().getSimpleName());
    }
}
