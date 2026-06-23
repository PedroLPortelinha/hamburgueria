package br.com.burgerflow.menu.flyweight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ChaveIngredienteTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ChaveIngrediente", new ChaveIngrediente().getClass().getSimpleName());
    }
}
