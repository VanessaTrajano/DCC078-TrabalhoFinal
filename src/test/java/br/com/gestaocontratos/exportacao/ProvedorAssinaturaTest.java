package br.com.gestaocontratos.exportacao;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProvedorAssinaturaTest {

    @Test
    void deveAssinarComIcpBrasil() {
        IProvedorAssinatura provedor = new AssinaturaIcpBrasil();

        assertEquals(
                "Conteúdo do contrato | Assinado via ICP-Brasil",
                provedor.assinar("Conteúdo do contrato")
        );
    }

    @Test
    void deveAssinarComApiExternaAdaptada() {
        IProvedorAssinatura provedor = new AssinaturaExternaAdapter(new ApiDocuSignLegada());

        assertEquals(
                "Conteúdo do contrato | DocuSign[eIDAS]",
                provedor.assinar("Conteúdo do contrato")
        );
    }
}