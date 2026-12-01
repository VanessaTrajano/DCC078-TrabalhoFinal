package br.com.gestaocontratos.exportacao;

import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProcessadorPadraoTest {

    private Contrato contrato;

    @BeforeEach
    void setUp() {
        contrato = new ContratoBuilder()
                .setCodigo(1)
                .setTitulo("Prestação de Serviços")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(1000.0)
                .setEstrategiaTributaria("IsentoImposto")
                .build();
    }

    @Test
    void deveExportarContratoAprovadoComFabricaNacional() {
        contrato.aprovar();
        ProcessadorExportacao processador = new ProcessadorPadrao(new FabricaNacional());

        assertEquals(
                "[PDF] Prestação de Serviços | Partes: Empresa A e Empresa B | Total: R$ 1000.00 [MARCA D'ÁGUA: CONFIDENCIAL] | Assinado via ICP-Brasil",
                processador.exportar(contrato)
        );
    }

    @Test
    void deveExportarContratoAprovadoComFabricaInternacional() {
        contrato.aprovar();
        ProcessadorExportacao processador = new ProcessadorPadrao(new FabricaInternacional());

        assertEquals(
                "<html><h1>Prestação de Serviços</h1><p>Partes: Empresa A e Empresa B | Total: R$ 1000.00</p></html> [MARCA D'ÁGUA: CONFIDENCIAL] | DocuSign[eIDAS]",
                processador.exportar(contrato)
        );
    }

    @Test
    void deveRetornarExcecaoParaContratoNulo() {
        try {
            ProcessadorExportacao processador = new ProcessadorPadrao(new FabricaNacional());
            processador.exportar(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Contrato inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaContratoNaoAprovado() {
        try {
            ProcessadorExportacao processador = new ProcessadorPadrao(new FabricaNacional());
            processador.exportar(contrato);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Apenas contratos aprovados podem ser exportados", e.getMessage());
        }
    }
}