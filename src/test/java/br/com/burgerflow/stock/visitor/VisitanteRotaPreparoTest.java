package br.com.burgerflow.stock.visitor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class VisitanteRotaPreparoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("VisitanteRotaPreparo", new VisitanteRotaPreparo().getClass().getSimpleName());
    }
}
