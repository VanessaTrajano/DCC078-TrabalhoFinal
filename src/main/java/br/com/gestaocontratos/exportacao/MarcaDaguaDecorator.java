package br.com.gestaocontratos.exportacao;

public class MarcaDaguaDecorator extends DocumentoDecorator {

    private String texto;

    public MarcaDaguaDecorator(DocumentoExportavel documento, String texto) {
        super(documento);
        this.texto = texto;
    }

    @Override
    public String getTextoAdicional() {
        return "[MARCA D'ÁGUA: " + texto + "]";
    }
}