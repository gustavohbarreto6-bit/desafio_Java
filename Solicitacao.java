package br.com.smartdesk.model;

public class Solicitacao {

    private String categoria;
    private String descricao;

    public Solicitacao(String categoria, String descricao) {
        this.categoria = categoria;
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }
}
