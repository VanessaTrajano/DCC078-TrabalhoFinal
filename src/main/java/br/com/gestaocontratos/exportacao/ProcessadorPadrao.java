package br.com.gestaocontratos.exportacao;

import br.com.gestaocontratos.dominio.Contrato;

public class ProcessadorPadrao extends ProcessadorExportacao {

    public ProcessadorPadrao(FabricaExportacao fabrica) {
        super(fabrica);
    }

    @Override
    protected DocumentoExportavel criarDocumento(Contrato contrato, FormatadorSaida formatador) {
        return new DocumentoServico(contrato, formatador);
    }

    @Override
    protected DocumentoExportavel aplicarDecoradores(DocumentoExportavel documento) {
        return new MarcaDaguaDecorator(documento, "CONFIDENCIAL");
    }
}