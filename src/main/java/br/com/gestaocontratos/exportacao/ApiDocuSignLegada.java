package br.com.gestaocontratos.exportacao;

public class ApiDocuSignLegada {

    public String aplicarSeloDigital(String payload, String padraoInternacional) {
        return payload + " | DocuSign[" + padraoInternacional + "]";
    }
}