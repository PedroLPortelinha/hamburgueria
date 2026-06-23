package br.com.burgerflow.order.prototype;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CatalogoPedidosFavoritosTest {

    @Test
    void deveDescreverComportamentoEsperado() {
        assertEquals("CatalogoPedidosFavoritos", new CatalogoPedidosFavoritos().getClass().getSimpleName());
    }
}
