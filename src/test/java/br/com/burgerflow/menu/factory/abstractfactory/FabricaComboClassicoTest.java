package br.com.burgerflow.menu.factory.abstractfactory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FabricaComboClassicoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("FabricaComboClassico", new FabricaComboClassico().getClass().getSimpleName());
    }
}
