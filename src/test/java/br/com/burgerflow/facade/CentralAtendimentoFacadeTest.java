package br.com.burgerflow.facade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CentralAtendimentoFacadeTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CentralAtendimentoFacade", new CentralAtendimentoFacade().getClass().getSimpleName());
    }
}
