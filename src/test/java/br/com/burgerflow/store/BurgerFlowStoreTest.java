package br.com.burgerflow.store;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BurgerFlowStoreTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("BurgerFlowStore", BurgerFlowStore.getInstance().getClass().getSimpleName());
    }
}
