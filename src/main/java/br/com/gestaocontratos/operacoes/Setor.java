package br.com.gestaocontratos.operacoes;

public interface Setor {
    String receberAviso(String mensagem);
    String getUltimoAviso();
}