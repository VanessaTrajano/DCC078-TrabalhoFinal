package br.com.gestaocontratos.exportacao;

public class AssinaturaExternaAdapter implements IProvedorAssinatura {

    private ApiDocuSignLegada apiLegada;

    public AssinaturaExternaAdapter(ApiDocuSignLegada apiLegada) {
        this.apiLegada = apiLegada;
    }

    @Override
    public String assinar(String conteudo) {
        return apiLegada.aplicarSeloDigital(conteudo, "eIDAS");
    }
}