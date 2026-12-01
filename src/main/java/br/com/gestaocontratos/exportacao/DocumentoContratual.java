package br.com.gestaocontratos.exportacao;

import br.com.gestaocontratos.dominio.Contrato;

public abstract class DocumentoContratual implements DocumentoExportavel {

    protected Contrato contrato;
    protected FormatadorSaida formatador;

    public DocumentoContratual(Contrato contrato, FormatadorSaida formatador) {
        this.contrato = contrato;
        this.formatador = formatador;
    }
}