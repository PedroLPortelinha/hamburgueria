package br.com.burgerflow.payment.external;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ServicoVoucherLegadoTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("ServicoVoucherLegado", new ServicoVoucherLegado().getClass().getSimpleName());
    }
}
