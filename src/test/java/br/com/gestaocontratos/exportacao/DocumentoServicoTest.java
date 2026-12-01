package br.com.gestaocontratos.exportacao;

import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DocumentoServicoTest {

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
    void deveFormatarDocumentoEmPDF() {
        DocumentoExportavel documento = new DocumentoServico(contrato, new FormatadorPDF());

        assertEquals(
                "[PDF] Prestação de Serviços | Partes: Empresa A e Empresa B | Total: R$ 1000.00",
                documento.gerarConteudo()
        );
    }

    @Test
    void deveFormatarDocumentoEmHTML() {
        DocumentoExportavel documento = new DocumentoServico(contrato, new FormatadorHTML());

        assertEquals(
                "<html><h1>Prestação de Serviços</h1><p>Partes: Empresa A e Empresa B | Total: R$ 1000.00</p></html>",
                documento.gerarConteudo()
        );
    }

    @Test
    void deveAplicarMarcaDaguaNoDocumento() {
        DocumentoExportavel documento = new MarcaDaguaDecorator(
                new DocumentoServico(contrato, new FormatadorPDF()),
                "CONFIDENCIAL"
        );

        assertEquals(
                "[PDF] Prestação de Serviços | Partes: Empresa A e Empresa B | Total: R$ 1000.00 [MARCA D'ÁGUA: CONFIDENCIAL]",
                documento.gerarConteudo()
        );
    }
}