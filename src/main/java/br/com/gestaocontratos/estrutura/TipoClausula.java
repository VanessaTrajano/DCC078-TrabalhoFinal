package br.com.gestaocontratos.estrutura;

public class TipoClausula {

    private final String nome;
    private final String textoPadrao;

    public TipoClausula(String nome, String textoPadrao) {
        this.nome = nome;
        this.textoPadrao = textoPadrao;
    }

    public String getNome() {
        return nome;
    }

    public String getTextoPadrao() {
        return textoPadrao;
    }
}