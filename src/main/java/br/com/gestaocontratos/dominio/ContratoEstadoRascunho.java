package br.com.gestaocontratos.dominio;

public class ContratoEstadoRascunho extends ContratoEstado {

    private ContratoEstadoRascunho() {}
    private static ContratoEstadoRascunho instance = new ContratoEstadoRascunho();

    public static ContratoEstadoRascunho getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Rascunho";
    }

    @Override
    public boolean enviarParaRevisao(Contrato contrato) {
        contrato.setEstado(ContratoEstadoEmRevisao.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(Contrato contrato) {
        contrato.setEstado(ContratoEstadoCancelado.getInstance());
        return true;
    }
}