package br.com.gestaocontratos;

import br.com.gestaocontratos.acesso.RepositorioContratos;
import br.com.gestaocontratos.acesso.Usuario;
import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoEstadoRascunho;
import br.com.gestaocontratos.dominio.NotificadorObserver;
import br.com.gestaocontratos.estrutura.Clausula;
import br.com.gestaocontratos.estrutura.SecaoContrato;
import br.com.gestaocontratos.estrutura.TipoClausula;
import br.com.gestaocontratos.estrutura.TipoClausulaFactory;
import br.com.gestaocontratos.exportacao.FabricaInternacional;
import br.com.gestaocontratos.exportacao.FabricaNacional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GestaoContratoFacadeTest {

    private GestaoContratoFacade facade;
    private SecaoContrato estruturaPadrao;

    @BeforeEach
    void setUp() {
        RepositorioContratos.getInstancia().limpar();
        TipoClausulaFactory.limparCache();
        facade = new GestaoContratoFacade();

        TipoClausula tipoTaxa = TipoClausulaFactory.getTipoClausula("Taxa", "Taxa adicional");
        estruturaPadrao = new SecaoContrato("Financeiro");
        estruturaPadrao.adicionarElemento(new Clausula("Adicional", tipoTaxa, "valorBase * 0.10 + 50"));
    }

    @Test
    void deveCadastrarEConsultarValorTotalComoAdministrador() {
        facade.cadastrarContrato(1, "Contrato de Software", "Empresa A", "Empresa B",
                1000.0, estruturaPadrao, "ImpostoServicos");

        Usuario admin = new Usuario("Ana", true);

        // Subtotal: 1000 + (1000 * 0.10 + 50) = 1150 | Imposto (5%): 57.5 | Total: 1207.5
        assertEquals(1207.5, facade.consultarValorTotal(1, admin));
    }

    @Test
    void deveRetornarExcecaoParaUsuarioSemPermissaoNaConsulta() {
        facade.cadastrarContrato(1, "Contrato de Software", "Empresa A", "Empresa B",
                1000.0, estruturaPadrao, "ImpostoServicos");

        try {
            facade.consultarValorTotal(1, new Usuario("Carlos", false));
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Usuário não autorizado", e.getMessage());
        }
    }

    @Test
    void deveClonarECadastrarNovoContratoPelaFachada() throws CloneNotSupportedException {
        facade.cadastrarContrato(1, "Contrato de Software", "Empresa A", "Empresa B",
                1000.0, estruturaPadrao, "ImpostoServicos");

        Contrato clone = facade.clonarECadastrarContrato(1, 2, "Parceiro C");

        assertEquals("Parceiro C", clone.getContratado());
    }

    @Test
    void deveAprovarContratoENotificarSetorFinanceiro() {
        facade.cadastrarContrato(1, "Contrato de Software", "Empresa A", "Empresa B",
                1000.0, estruturaPadrao, "ImpostoServicos");

        String retorno = facade.aprovarContrato(1);

        assertEquals(
                "Financeiro recebeu: Contrato 1 (Aprovado por Jurídico) liberado para faturamento",
                retorno
        );
    }

    @Test
    void deveDesfazerUltimaOperacaoPelaFachada() {
        Contrato contrato = facade.cadastrarContrato(1, "Contrato de Software", "Empresa A", "Empresa B",
                1000.0, estruturaPadrao, "ImpostoServicos");

        facade.aprovarContrato(1);
        facade.desfazerUltimaOperacao();

        assertEquals(ContratoEstadoRascunho.getInstance(), contrato.getEstado());
    }

    @Test
    void deveRetornarExcecaoAoExportarContratoInexistente() {
        try {
            facade.exportarContrato(99, new FabricaNacional());
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Contrato não encontrado", e.getMessage());
        }
    }

    @Test
    void deveExecutarFluxoCompletoComExportacaoNacional() {
        Contrato contrato = facade.cadastrarContrato(1, "Contrato de Software", "Empresa A", "Empresa B",
                1000.0, estruturaPadrao, "ImpostoServicos");

        NotificadorObserver observer = new NotificadorObserver("Diretoria");
        observer.acompanhar(contrato);

        facade.aprovarContrato(1);
        String documentoFinal = facade.exportarContrato(1, new FabricaNacional());

        assertEquals(
                "[PDF] Contrato de Software | Partes: Empresa A e Empresa B | Total: R$ 1207.50 [MARCA D'ÁGUA: CONFIDENCIAL] | Assinado via ICP-Brasil",
                documentoFinal
        );
    }

    @Test
    void deveExecutarFluxoCompletoComCloneEExportacaoInternacional() throws CloneNotSupportedException {
        facade.cadastrarContrato(1, "Contrato de Software", "Empresa A", "Empresa B",
                1000.0, estruturaPadrao, "ImpostoServicos");
        facade.aprovarContrato(1);

        facade.clonarECadastrarContrato(1, 2, "Parceiro Internacional");
        facade.aprovarContrato(2);
        String documentoFinal = facade.exportarContrato(2, new FabricaInternacional());

        assertEquals(
                "<html><h1>Contrato de Software</h1><p>Partes: Empresa A e Parceiro Internacional | Total: R$ 1207.50</p></html> [MARCA D'ÁGUA: CONFIDENCIAL] | DocuSign[eIDAS]",
                documentoFinal
        );
    }
}