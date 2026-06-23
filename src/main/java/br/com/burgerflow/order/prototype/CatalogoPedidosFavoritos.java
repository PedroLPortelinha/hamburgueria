package br.com.burgerflow.order.prototype;

import java.util.*;
public class CatalogoPedidosFavoritos {
    private final Map<String, PrototipoPedidoFavorito> modelos = new HashMap<>();
    public void registrarModelo(String clienteId, PrototipoPedidoFavorito prototipo){ modelos.put(clienteId, prototipo); }
    public PrototipoPedidoFavorito buscarModelo(String clienteId){ return modelos.get(clienteId); }
    public int quantidade(){ return modelos.size(); }
}
