package br.com.burgerflow.notification.bridge;

public class CanalWhatsapp implements CanalNotificacao {
    private String ultimo = "";
    public void enviar(String destino, String conteudo){ ultimo = destino + ":" + conteudo; }
    public String ultimoConteudo(){ return ultimo; }
}
