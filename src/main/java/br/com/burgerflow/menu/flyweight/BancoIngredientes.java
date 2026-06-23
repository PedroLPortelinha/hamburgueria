package br.com.burgerflow.menu.flyweight;

import java.util.*;
public class BancoIngredientes {
    private final Map<ChaveIngrediente, IngredienteCompartilhado> ingredientes = new HashMap<>();
    public IngredienteCompartilhado obterIngrediente(ChaveIngrediente chave){ return ingredientes.computeIfAbsent(chave, k -> new IngredienteBase(k, k.getCodigo(), "GERAL")); }
    public IngredienteCompartilhado registrarIngrediente(ChaveIngrediente chave, String nome, String categoria){ IngredienteCompartilhado i = new IngredienteBase(chave,nome,categoria); ingredientes.put(chave,i); return i; }
    public int quantidadeRegistrada(){ return ingredientes.size(); }
}
