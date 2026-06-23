package br.com.burgerflow.order.command;

import java.util.*;
public class HistoricoComandos {
    private final Deque<ComandoPedido> comandos = new ArrayDeque<>();
    public void executarComando(ComandoPedido comando){ comando.executar(); comandos.push(comando); }
    public void desfazerUltimo(){ if(!comandos.isEmpty()) comandos.pop().desfazer(); }
    public int tamanho(){ return comandos.size(); }
}
