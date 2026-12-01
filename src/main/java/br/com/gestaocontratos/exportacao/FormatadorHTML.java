package br.com.gestaocontratos.exportacao;

public class FormatadorHTML implements FormatadorSaida {

    @Override
    public String formatar(String titulo, String corpo) {
        return "<html><h1>" + titulo + "</h1><p>" + corpo + "</p></html>";
    }
}