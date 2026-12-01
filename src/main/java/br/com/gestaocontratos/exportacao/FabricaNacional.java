package br.com.gestaocontratos.exportacao;

public class FabricaNacional implements FabricaExportacao {

    @Override
    public FormatadorSaida criarFormatador() {
        return new FormatadorPDF();
    }

    @Override
    public IProvedorAssinatura criarProvedorAssinatura() {
        return new AssinaturaIcpBrasil();
    }
}