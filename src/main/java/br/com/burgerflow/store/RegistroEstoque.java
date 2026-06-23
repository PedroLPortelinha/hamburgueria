package br.com.burgerflow.store;

import java.util.*;
import br.com.burgerflow.menu.flyweight.ChaveIngrediente;
public class RegistroEstoque {
    private final Map<ChaveIngrediente,Integer> quantidades = new HashMap<>();
    public void registrar(ChaveIngrediente chave, int quantidade){ quantidades.put(chave, quantidade); }
    public boolean possui(ChaveIngrediente chave, int quantidade){ return quantidades.getOrDefault(chave, 0) >= quantidade; }
    public void baixar(ChaveIngrediente chave, int quantidade){ quantidades.put(chave, Math.max(0, quantidades.getOrDefault(chave,0)-quantidade)); }
    public int quantidade(ChaveIngrediente chave){ return quantidades.getOrDefault(chave,0); }
}
