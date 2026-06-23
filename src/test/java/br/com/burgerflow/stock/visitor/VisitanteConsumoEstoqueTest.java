package br.com.burgerflow.stock.visitor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class VisitanteConsumoEstoqueTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("VisitanteConsumoEstoque", new VisitanteConsumoEstoque().getClass().getSimpleName());
    }
}
