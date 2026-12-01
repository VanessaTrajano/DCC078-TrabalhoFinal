package br.com.gestaocontratos.exportacao;

public class FormatadorPDF implements FormatadorSaida {

    @Override
    public String formatar(String titulo, String corpo) {
        return "[PDF] " + titulo + " | " + corpo;
    }
}