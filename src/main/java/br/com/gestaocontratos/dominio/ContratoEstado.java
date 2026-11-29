package br.com.gestaocontratos.dominio;

public abstract class ContratoEstado {

    public abstract String getEstado();

    public boolean aprovar(Contrato contrato) {
        return false;
    }

    public boolean cancelar(Contrato contrato) {
        return false;
    }
}