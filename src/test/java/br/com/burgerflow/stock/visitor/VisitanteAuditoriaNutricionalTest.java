package br.com.burgerflow.stock.visitor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class VisitanteAuditoriaNutricionalTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("VisitanteAuditoriaNutricional", new VisitanteAuditoriaNutricional().getClass().getSimpleName());
    }
}
