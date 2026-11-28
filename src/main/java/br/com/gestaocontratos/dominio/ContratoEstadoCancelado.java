package br.com.gestaocontratos.dominio;

public class ContratoEstadoCancelado extends ContratoEstado {

    private ContratoEstadoCancelado() {}
    private static ContratoEstadoCancelado instance = new ContratoEstadoCancelado();

    public static ContratoEstadoCancelado getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Cancelado";
    }
}