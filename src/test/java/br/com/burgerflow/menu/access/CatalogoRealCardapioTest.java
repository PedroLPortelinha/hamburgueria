package br.com.burgerflow.menu.access;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CatalogoRealCardapioTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CatalogoRealCardapio", new CatalogoRealCardapio().getClass().getSimpleName());
    }
}
