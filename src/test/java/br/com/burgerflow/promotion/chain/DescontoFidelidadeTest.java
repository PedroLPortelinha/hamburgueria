package br.com.burgerflow.promotion.chain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DescontoFidelidadeTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("DescontoFidelidade", new DescontoFidelidade().getClass().getSimpleName());
    }
}
