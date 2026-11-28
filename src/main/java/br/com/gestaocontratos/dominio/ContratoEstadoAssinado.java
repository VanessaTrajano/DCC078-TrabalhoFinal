package br.com.gestaocontratos.dominio;

public class ContratoEstadoAssinado extends ContratoEstado {

    private ContratoEstadoAssinado() {}
    private static ContratoEstadoAssinado instance = new ContratoEstadoAssinado();

    public static ContratoEstadoAssinado getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Assinado";
    }
}