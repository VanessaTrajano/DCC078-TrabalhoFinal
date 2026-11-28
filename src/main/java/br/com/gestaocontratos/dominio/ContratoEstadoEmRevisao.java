package br.com.gestaocontratos.dominio;

public class ContratoEstadoEmRevisao extends ContratoEstado {

    private ContratoEstadoEmRevisao() {}
    private static ContratoEstadoEmRevisao instance = new ContratoEstadoEmRevisao();

    public static ContratoEstadoEmRevisao getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Em Revisão";
    }

    @Override
    public boolean aprovar(Contrato contrato) {
        contrato.setEstado(ContratoEstadoAprovado.getInstance());
        return true;
    }

    @Override
    public boolean retornarParaRascunho(Contrato contrato) {
        contrato.setEstado(ContratoEstadoRascunho.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(Contrato contrato) {
        contrato.setEstado(ContratoEstadoCancelado.getInstance());
        return true;
    }
}