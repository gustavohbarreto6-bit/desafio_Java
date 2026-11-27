package br.com.smartdesk.atendimento;

import br.com.smartdesk.model.Solicitacao;

public class AtendenteFinanceiro extends Atendente {

    @Override
    protected boolean podeAtender(Solicitacao solicitacao) {
        return solicitacao.getCategoria().equals("FINANCEIRO");
    }

    @Override
    protected String processar(Solicitacao solicitacao) {
        return "Solicitacao encaminhada para Financeiro: "
                + solicitacao.getDescricao();
    }
}
