package br.com.gestaocontratos.estrutura;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TipoClausulaFactoryTest {

    @BeforeEach
    void setUp() {
        TipoClausulaFactory.limparCache();
    }

    @Test
    void deveReutilizarMesmaInstanciaParaMesmoTipo() {
        TipoClausula t1 = TipoClausulaFactory.getTipoClausula("Confidencialidade", "Sigilo absoluto");
        TipoClausula t2 = TipoClausulaFactory.getTipoClausula("Confidencialidade", "Outro texto");

        assertSame(t1, t2);
    }

    @Test
    void deveContarApenasTiposUnicosNoCache() {
        TipoClausulaFactory.getTipoClausula("Multa", "Multa por atraso");
        TipoClausulaFactory.getTipoClausula("Multa", "Multa por atraso");
        TipoClausulaFactory.getTipoClausula("Rescisão", "Aviso prévio de 30 dias");

        assertEquals(2, TipoClausulaFactory.getTotalTipos());
    }
}