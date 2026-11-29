package br.com.gestaocontratos.dominio;

import br.com.gestaocontratos.estrutura.Clausula;
import br.com.gestaocontratos.estrutura.SecaoContrato;
import br.com.gestaocontratos.estrutura.TipoClausula;
import br.com.gestaocontratos.estrutura.TipoClausulaFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContratoTest {

    private Contrato contrato;

    @BeforeEach
    void setUp() {
        contrato = new ContratoBuilder()
                .setCodigo(1)
                .setTitulo("Contrato Padrão")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(1000.0)
                .build();
    }

    @Test
    void deveAprovarContratoRascunho() {
        contrato.aprovar();
        assertEquals(ContratoEstadoAprovado.getInstance(), contrato.getEstado());
    }

    @Test
    void deveCancelarContratoRascunho() {
        contrato.cancelar();
        assertEquals(ContratoEstadoCancelado.getInstance(), contrato.getEstado());
    }

    @Test
    void deveCancelarContratoAprovado() {
        contrato.aprovar();
        contrato.cancelar();
        assertEquals(ContratoEstadoCancelado.getInstance(), contrato.getEstado());
    }

    @Test
    void naoDeveAprovarContratoJaAprovado() {
        contrato.aprovar();
        assertFalse(contrato.aprovar());
    }

    @Test
    void naoDeveAprovarContratoCancelado() {
        contrato.cancelar();
        assertFalse(contrato.aprovar());
    }

    @Test
    void naoDeveCancelarContratoJaCancelado() {
        contrato.cancelar();
        assertFalse(contrato.cancelar());
    }

    @Test
    void deveArmazenarEstadosNoHistorico() {
        contrato.aprovar();
        contrato.cancelar();
        assertEquals(3, contrato.getEstados().size());
    }

    @Test
    void deveRestaurarEstadoInicial() {
        contrato.aprovar();
        contrato.restauraEstado(0);
        assertEquals(ContratoEstadoRascunho.getInstance(), contrato.getEstado());
    }

    @Test
    void deveRestaurarEstadoAnterior() {
        contrato.aprovar();
        contrato.cancelar();
        contrato.restauraEstado(1);
        assertEquals(ContratoEstadoAprovado.getInstance(), contrato.getEstado());
    }

    @Test
    void deveRetornarExcecaoParaIndiceInvalidoNaRestauracao() {
        try {
            contrato.restauraEstado(5);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Índice inválido", e.getMessage());
        }
    }

    @Test
    void deveIniciarCloneComoRascunho() throws CloneNotSupportedException {
        contrato.aprovar();
        Contrato clone = contrato.clone();
        assertEquals(ContratoEstadoRascunho.getInstance(), clone.getEstado());
    }

    @Test
    void deveClonarContratoComCopiaProfundaDaEstrutura() throws CloneNotSupportedException {
        TipoClausula tipo = TipoClausulaFactory.getTipoClausula("Multa", "Multa por atraso");
        SecaoContrato secao = new SecaoContrato("Financeiro");
        secao.adicionarElemento(new Clausula("Cláusula 1", tipo, "valorBase * 0.10"));
        contrato.setEstrutura(secao);

        Contrato clone = contrato.clone();
        clone.getEstrutura().setTitulo("Financeiro Alterado");

        assertEquals("Financeiro", contrato.getEstrutura().getTitulo());
    }
}