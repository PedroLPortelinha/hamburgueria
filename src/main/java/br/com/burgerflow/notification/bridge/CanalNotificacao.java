package br.com.burgerflow.notification.bridge;

public interface CanalNotificacao { void enviar(String destino, String conteudo); String ultimoConteudo(); }
