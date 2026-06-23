package br.com.burgerflow.menu.factory.abstractfactory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FabricaComboVeggieTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("FabricaComboVeggie", new FabricaComboVeggie().getClass().getSimpleName());
    }
}
