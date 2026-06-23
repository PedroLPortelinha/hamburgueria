package br.com.burgerflow.delivery;

public class ResultadoEntrega {
    private boolean entregue; private String previsao; private String entregador;
    public ResultadoEntrega(){ this(true, "10 min", "Equipe BurgerFlow"); }
    public ResultadoEntrega(boolean entregue, String previsao, String entregador){ this.entregue=entregue; this.previsao=previsao; this.entregador=entregador; }
    public boolean isEntregue(){ return entregue; }
    public String getPrevisao(){ return previsao; }
    public String getEntregador(){ return entregador; }
}
