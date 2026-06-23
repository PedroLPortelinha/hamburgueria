package br.com.burgerflow.stock.visitor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class VisitanteAuditoriaPrecoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("VisitanteAuditoriaPreco", new VisitanteAuditoriaPreco().getClass().getSimpleName());
    }
}
