package br.com.burgerflow.menu.flyweight;

import java.util.Objects;
public class ChaveIngrediente {
    private String codigo;
    public ChaveIngrediente(){ this("ING"); }
    public ChaveIngrediente(String codigo){ this.codigo=codigo; }
    public String getCodigo(){ return codigo; }
    public boolean equals(Object o){ return o instanceof ChaveIngrediente c && Objects.equals(codigo, c.codigo); }
    public int hashCode(){ return Objects.hash(codigo); }
}
