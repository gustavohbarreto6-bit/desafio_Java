package br.com.smartdesk.atendimento;

import br.com.smartdesk.model.Solicitacao;

public class AtendenteSuporte extends Atendente {

    @Override
    protected boolean podeAtender(Solicitacao solicitacao) {
        return solicitacao.getCategoria().equals("SUPORTE");
    }

    @Override
    protected String processar(Solicitacao solicitacao) {
        return "Solicitacao encaminhada para Suporte Tecnico: "
                + solicitacao.getDescricao();
    }
}
