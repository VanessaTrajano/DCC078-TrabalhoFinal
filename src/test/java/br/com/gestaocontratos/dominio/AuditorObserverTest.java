package br.com.gestaocontratos.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuditorObserverTest {

    private Contrato contrato;
    private AuditorObserver auditor;

    @BeforeEach
    void setUp() {
        contrato = new ContratoBuilder()
                .setCodigo(51)
                .setTitulo("Contrato SaaS")
                .setContratante(new Parte("Empresa X", "11.111.111/0001-11"))
                .setContratado(new Parte("Empresa Y", "22.222.222/0001-22"))
                .setValorBase(8000.0)
                .build();
        auditor = new AuditorObserver();
    }

    @Test
    void deveRegistrarLogAoMudarEstado() {
        auditor.monitorar(contrato);

        contrato.enviarParaRevisao();

        assertEquals(
                "[AUDITORIA] Contrato{codigo=51, titulo='Contrato SaaS', estado=Em Revisão} | Evento: Em Revisão",
                auditor.getUltimoLog()
        );
    }

    @Test
    void deveAcumularLogsEmMultiplasTransicoes() {
        auditor.monitorar(contrato);

        contrato.enviarParaRevisao();
        contrato.aprovar();

        assertEquals(2, auditor.getHistoricoLogs().size());
        assertEquals(
                "[AUDITORIA] Contrato{codigo=51, titulo='Contrato SaaS', estado=Aprovado} | Evento: Aprovado",
                auditor.getUltimoLog()
        );
    }

    @Test
    void deveRegistrarLogAoRestaurarEstadoAnterior() {
        auditor.monitorar(contrato);

        contrato.enviarParaRevisao();
        contrato.restauraEstado(0);

        assertEquals(2, auditor.getHistoricoLogs().size());
        assertEquals(
                "[AUDITORIA] Contrato{codigo=51, titulo='Contrato SaaS', estado=Rascunho} | Evento: Restaurado para: Rascunho",
                auditor.getUltimoLog()
        );
    }

    @Test
    void naoDeveRegistrarLogQuandoTransicaoForInvalida() {
        auditor.monitorar(contrato);

        contrato.assinar();

        assertTrue(auditor.getHistoricoLogs().isEmpty());
        assertNull(auditor.getUltimoLog());
    }
}