package br.com.gestaocontratos.exportacao;

public interface FabricaExportacao {
    FormatadorSaida criarFormatador();
    IProvedorAssinatura criarProvedorAssinatura();
}