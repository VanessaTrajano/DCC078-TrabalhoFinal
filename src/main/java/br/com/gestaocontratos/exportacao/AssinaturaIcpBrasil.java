package br.com.gestaocontratos.exportacao;

public class AssinaturaIcpBrasil implements IProvedorAssinatura {

    @Override
    public String assinar(String conteudo) {
        return conteudo + " | Assinado via ICP-Brasil";
    }
}