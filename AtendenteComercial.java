package br.com.smartdesk.atendimento;

import br.com.smartdesk.model.Solicitacao;

public class AtendenteComercial extends Atendente {

    @Override
    protected boolean podeAtender(Solicitacao solicitacao) {
        return solicitacao.getCategoria().equals("COMERCIAL");
    }

    @Override
    protected String processar(Solicitacao solicitacao) {
        return "Solicitacao encaminhada para Comercial: "
                + solicitacao.getDescricao();
    }
}
