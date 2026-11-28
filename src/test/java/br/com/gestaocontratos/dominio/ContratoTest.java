package br.com.gestaocontratos.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContratoTest {

    private Contrato contrato;

    @BeforeEach
    void setUp() {
        contrato = new ContratoBuilder()
                .setCodigo(1)
                .setTitulo("Contrato Padrão")
                .setContratante(new Parte("Empresa A", "11.111.111/0001-11"))
                .setContratado(new Parte("Empresa B", "22.222.222/0001-22"))
                .setValorBase(5000.0)
                .build();
    }

    @Nested
    class CicloDeVidaTest {

        // --- Rascunho ---

        @Test
        void deveEnviarContratoRascunhoParaRevisao() {
            assertTrue(contrato.enviarParaRevisao());
            assertEquals(ContratoEstadoEmRevisao.getInstance(), contrato.getEstado());
        }

        @Test
        void deveCancelarContratoRascunho() {
            assertTrue(contrato.cancelar());
            assertEquals(ContratoEstadoCancelado.getInstance(), contrato.getEstado());
        }

        @Test
        void naoDeveAprovarContratoRascunho() {
            assertFalse(contrato.aprovar());
            assertEquals(ContratoEstadoRascunho.getInstance(), contrato.getEstado());
        }

        @Test
        void naoDeveAssinarContratoRascunho() {
            assertFalse(contrato.assinar());
            assertEquals(ContratoEstadoRascunho.getInstance(), contrato.getEstado());
        }

        @Test
        void naoDeveRetornarParaRascunhoContratoJaEmRascunho() {
            assertFalse(contrato.retornarParaRascunho());
        }

        // --- Em Revisão ---

        @Test
        void deveAprovarContratoEmRevisao() {
            contrato.enviarParaRevisao();
            assertTrue(contrato.aprovar());
            assertEquals(ContratoEstadoAprovado.getInstance(), contrato.getEstado());
        }

        @Test
        void deveRetornarContratoEmRevisaoParaRascunho() {
            contrato.enviarParaRevisao();
            assertTrue(contrato.retornarParaRascunho());
            assertEquals(ContratoEstadoRascunho.getInstance(), contrato.getEstado());
        }

        @Test
        void deveCancelarContratoEmRevisao() {
            contrato.enviarParaRevisao();
            assertTrue(contrato.cancelar());
            assertEquals(ContratoEstadoCancelado.getInstance(), contrato.getEstado());
        }

        @Test
        void naoDeveAssinarContratoEmRevisao() {
            contrato.enviarParaRevisao();
            assertFalse(contrato.assinar());
            assertEquals(ContratoEstadoEmRevisao.getInstance(), contrato.getEstado());
        }

        @Test
        void naoDeveEnviarNovamenteParaRevisaoContratoEmRevisao() {
            contrato.enviarParaRevisao();
            assertFalse(contrato.enviarParaRevisao());
        }

        // --- Aprovado ---

        @Test
        void deveAssinarContratoAprovado() {
            contrato.enviarParaRevisao();
            contrato.aprovar();
            assertTrue(contrato.assinar());
            assertEquals(ContratoEstadoAssinado.getInstance(), contrato.getEstado());
        }

        @Test
        void deveCancelarContratoAprovado() {
            contrato.enviarParaRevisao();
            contrato.aprovar();
            assertTrue(contrato.cancelar());
            assertEquals(ContratoEstadoCancelado.getInstance(), contrato.getEstado());
        }

        @Test
        void naoDeveEnviarParaRevisaoContratoAprovado() {
            contrato.enviarParaRevisao();
            contrato.aprovar();
            assertFalse(contrato.enviarParaRevisao());
        }

        @Test
        void naoDeveRetornarParaRascunhoContratoAprovado() {
            contrato.enviarParaRevisao();
            contrato.aprovar();
            assertFalse(contrato.retornarParaRascunho());
        }

        // --- Estados Finais ---

        @Test
        void naoDevePermitirTransicoesEmContratoAssinado() {
            contrato.enviarParaRevisao();
            contrato.aprovar();
            contrato.assinar();

            assertFalse(contrato.enviarParaRevisao());
            assertFalse(contrato.aprovar());
            assertFalse(contrato.assinar());
            assertFalse(contrato.retornarParaRascunho());
            assertFalse(contrato.cancelar());
            assertEquals(ContratoEstadoAssinado.getInstance(), contrato.getEstado());
        }

        @Test
        void naoDevePermitirTransicoesEmContratoCancelado() {
            contrato.cancelar();

            assertFalse(contrato.enviarParaRevisao());
            assertFalse(contrato.aprovar());
            assertFalse(contrato.assinar());
            assertFalse(contrato.retornarParaRascunho());
            assertFalse(contrato.cancelar());
            assertEquals(ContratoEstadoCancelado.getInstance(), contrato.getEstado());
        }
    }

    @Nested
    class HistoricoTest {

        @Test
        void deveArmazenarHistoricoDeEstados() {
            contrato.enviarParaRevisao();
            contrato.aprovar();
            contrato.assinar();

            assertEquals(4, contrato.getEstados().size());
        }

        @Test
        void deveRestaurarEstadoInicial() {
            contrato.enviarParaRevisao();
            contrato.aprovar();

            contrato.restauraEstado(0);
            assertEquals(ContratoEstadoRascunho.getInstance(), contrato.getEstado());
        }

        @Test
        void deveRestaurarEstadoAnterior() {
            contrato.enviarParaRevisao();
            contrato.aprovar();
            contrato.cancelar();

            contrato.restauraEstado(2);
            assertEquals(ContratoEstadoAprovado.getInstance(), contrato.getEstado());
        }

        @Test
        void deveRetornarExcecaoParaIndiceNegativo() {
            try {
                contrato.restauraEstado(-1);
                fail();
            } catch (IllegalArgumentException e) {
                assertEquals("Índice inválido", e.getMessage());
            }
        }

        @Test
        void deveRetornarExcecaoParaIndiceAcimaDoLimite() {
            try {
                contrato.restauraEstado(1);
                fail();
            } catch (IllegalArgumentException e) {
                assertEquals("Índice inválido", e.getMessage());
            }
        }
    }

    @Nested
    class ClonagemTest {

        @Test
        void deveClonarContratoComCopiaProfundaDasPartes() throws CloneNotSupportedException {
            Contrato clone = contrato.clone();
            clone.setCodigo(2);
            clone.getContratante().setNome("Empresa Alterada");
            clone.getContratado().setDocumento("99.999.999/0001-99");

            assertEquals("Empresa A", contrato.getContratante().getNome());
            assertEquals("22.222.222/0001-22", contrato.getContratado().getDocumento());
            assertEquals("Empresa Alterada", clone.getContratante().getNome());
            assertEquals("99.999.999/0001-99", clone.getContratado().getDocumento());
        }

        @Test
        void deveIniciarContratoClonadoComoRascunhoComHistoricoProprio() throws CloneNotSupportedException {
            contrato.enviarParaRevisao();
            contrato.aprovar();

            Contrato clone = contrato.clone();

            assertEquals(ContratoEstadoAprovado.getInstance(), contrato.getEstado());
            assertEquals(3, contrato.getEstados().size());
            assertEquals(ContratoEstadoRascunho.getInstance(), clone.getEstado());
            assertEquals(1, clone.getEstados().size());
        }
    }
}