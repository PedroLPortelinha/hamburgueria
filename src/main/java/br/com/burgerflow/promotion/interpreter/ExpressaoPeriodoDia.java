package br.com.burgerflow.promotion.interpreter;

import br.com.burgerflow.model.Pedido;
import br.com.burgerflow.store.BurgerFlowStore;
public class ExpressaoPeriodoDia implements ExpressaoPromocao {
    private String periodo;
    public ExpressaoPeriodoDia(){ this("NOITE"); }
    public ExpressaoPeriodoDia(String periodo){ this.periodo=periodo; }
    public boolean interpretar(Pedido pedido){ return periodo.equals(BurgerFlowStore.getInstance().getConfiguracao().getTurnoAtual()); }
}
