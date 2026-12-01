package br.com.gestaocontratos.exportacao;

public abstract class DocumentoDecorator implements DocumentoExportavel {

    private DocumentoExportavel documento;

    public DocumentoDecorator(DocumentoExportavel documento) {
        this.documento = documento;
    }

    public DocumentoExportavel getDocumento() {
        return documento;
    }

    public abstract String getTextoAdicional();

    @Override
    public String gerarConteudo() {
        return this.documento.gerarConteudo() + " " + getTextoAdicional();
    }
}