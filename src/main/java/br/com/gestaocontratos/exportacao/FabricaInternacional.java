package br.com.gestaocontratos.exportacao;

public class FabricaInternacional implements FabricaExportacao {

    @Override
    public FormatadorSaida criarFormatador() {
        return new FormatadorHTML();
    }

    @Override
    public IProvedorAssinatura criarProvedorAssinatura() {
        return new AssinaturaExternaAdapter(new ApiDocuSignLegada());
    }
}