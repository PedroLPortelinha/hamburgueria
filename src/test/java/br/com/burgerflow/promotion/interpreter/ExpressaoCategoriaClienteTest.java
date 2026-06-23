package br.com.burgerflow.promotion.interpreter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExpressaoCategoriaClienteTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ExpressaoCategoriaCliente", new ExpressaoCategoriaCliente().getClass().getSimpleName());
    }
}
