package br.com.gestaocontratos.dominio;

public class ContratoEstadoAprovado extends ContratoEstado {

    private ContratoEstadoAprovado() {}
    private static ContratoEstadoAprovado instance = new ContratoEstadoAprovado();

    public static ContratoEstadoAprovado getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Aprovado";
    }

    @Override
    public boolean assinar(Contrato contrato) {
        contrato.setEstado(ContratoEstadoAssinado.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(Contrato contrato) {
        contrato.setEstado(ContratoEstadoCancelado.getInstance());
        return true;
    }
}