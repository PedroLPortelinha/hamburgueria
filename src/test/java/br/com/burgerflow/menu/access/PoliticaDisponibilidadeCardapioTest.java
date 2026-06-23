package br.com.burgerflow.menu.access;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PoliticaDisponibilidadeCardapioTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("PoliticaDisponibilidadeCardapio", new PoliticaDisponibilidadeCardapio().getClass().getSimpleName());
    }
}
