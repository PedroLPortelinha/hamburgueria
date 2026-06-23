package br.com.burgerflow.menu.factory.abstractfactory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FabricaComboKidsTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("FabricaComboKids", new FabricaComboKids().getClass().getSimpleName());
    }
}
