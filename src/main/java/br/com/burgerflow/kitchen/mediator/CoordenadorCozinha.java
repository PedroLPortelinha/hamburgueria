package br.com.burgerflow.kitchen.mediator;

import java.util.*;
import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.kitchen.template.TemplatePreparoRefeicao;
import br.com.burgerflow.kitchen.template.PreparoComboBurger;
import br.com.burgerflow.order.state.*;
public class CoordenadorCozinha implements MediadorCozinha {
    private final List<EstacaoCozinha> estacoes = new ArrayList<>();
    private TemplatePreparoRefeicao template;
    private int concluidas;
    public CoordenadorCozinha(){ this(new PreparoComboBurger()); }
    public CoordenadorCozinha(TemplatePreparoRefeicao template){ this.template=template; estacoes.add(new EstacaoChapa(this)); estacoes.add(new EstacaoFritura(this)); estacoes.add(new EstacaoBebidas(this)); estacoes.add(new EstacaoEmbalagem(this)); }
    public void receberPedidoPago(Pedido pedido){ pedido.alterarEstado(new EstadoPreparando()); template.preparar(pedido); for(EstacaoCozinha e: estacoes){ e.preparar(pedido); } }
    public void notificarEstacaoFinalizada(EstacaoCozinha estacao, Pedido pedido){ concluidas++; if(concluidas >= estacoes.size()){ pedido.alterarEstado(new EstadoPronto()); } }
    public int getConcluidas(){ return concluidas; }
}
