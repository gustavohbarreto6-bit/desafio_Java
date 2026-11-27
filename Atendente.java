package br.com.smartdesk.atendimento;

import br.com.smartdesk.model.Solicitacao;

public abstract class Atendente {

    private Atendente proximo;

    public Atendente setProximo(Atendente proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public String atender(Solicitacao solicitacao) {

        if (podeAtender(solicitacao)) {
            return processar(solicitacao);
        }

        if (proximo != null) {
            return proximo.atender(solicitacao);
        }

        return "Solicitacao nao atendida.";
    }

    protected abstract boolean podeAtender(
        Solicitacao solicitacao
    );

    protected abstract String processar(
        Solicitacao solicitacao
    );
}
