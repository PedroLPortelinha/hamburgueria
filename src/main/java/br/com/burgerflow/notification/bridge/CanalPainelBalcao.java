package br.com.burgerflow.notification.bridge;

public class CanalPainelBalcao implements CanalNotificacao {
    private String ultimo = "";
    public void enviar(String destino, String conteudo){ ultimo = destino + ":" + conteudo; }
    public String ultimoConteudo(){ return ultimo; }
}
