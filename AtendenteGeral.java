package br.com.smartdesk.atendimento;

import br.com.smartdesk.model.Solicitacao;

public class AtendenteGeral extends Atendente {

    @Override
    protected boolean podeAtender(Solicitacao solicitacao) {
        return true;
    }

    @Override
    protected String processar(Solicitacao solicitacao) {
        return "Solicitacao encaminhada para Atendimento Geral: "
                + solicitacao.getDescricao();
    }
}
