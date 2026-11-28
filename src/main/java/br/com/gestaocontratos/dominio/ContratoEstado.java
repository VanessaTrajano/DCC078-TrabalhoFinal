package br.com.gestaocontratos.dominio;

public abstract class ContratoEstado {

    public abstract String getEstado();

    public boolean enviarParaRevisao(Contrato contrato) {
        return false;
    }

    public boolean aprovar(Contrato contrato) {
        return false;
    }

    public boolean assinar(Contrato contrato) {
        return false;
    }

    public boolean retornarParaRascunho(Contrato contrato) {
        return false;
    }

    public boolean cancelar(Contrato contrato) {
        return false;
    }
}