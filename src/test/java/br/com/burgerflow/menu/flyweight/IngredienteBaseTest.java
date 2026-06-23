package br.com.burgerflow.menu.flyweight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class IngredienteBaseTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("IngredienteBase", new IngredienteBase().getClass().getSimpleName());
    }
}
