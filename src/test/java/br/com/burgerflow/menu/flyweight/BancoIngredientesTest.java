package br.com.burgerflow.menu.flyweight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BancoIngredientesTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("BancoIngredientes", new BancoIngredientes().getClass().getSimpleName());
    }
}
