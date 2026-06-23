package br.com.burgerflow.store;

public class ConfiguracaoLoja {
    private String nomeLoja = "BurgerFlow";
    private boolean aberta = true;
    private String turnoAtual = "NOITE";
    public String getNomeLoja(){ return nomeLoja; }
    public boolean isAberta(){ return aberta; }
    public String getTurnoAtual(){ return turnoAtual; }
    public void fechar(){ aberta=false; }
    public void abrir(){ aberta=true; }
}
