package br.com.gestaocontratos.dominio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContratoBuilderTest {

    @Test
    void deveRetornarExcecaoParaContratoSemCodigo() {
        try {
            ContratoBuilder builder = new ContratoBuilder();
            builder.setTitulo("Prestação de Serviços")
                    .setContratante(new Parte("Empresa A", "11.111.111/0001-11"))
                    .setContratado(new Parte("Empresa B", "22.222.222/0001-22"))
                    .setValorBase(10000.0)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Código do contrato inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaContratoSemTitulo() {
        try {
            ContratoBuilder builder = new ContratoBuilder();
            builder.setCodigo(1)
                    .setContratante(new Parte("Empresa A", "11.111.111/0001-11"))
                    .setContratado(new Parte("Empresa B", "22.222.222/0001-22"))
                    .setValorBase(10000.0)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Título do contrato inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaContratoSemContratante() {
        try {
            ContratoBuilder builder = new ContratoBuilder();
            builder.setCodigo(1)
                    .setTitulo("Prestação de Serviços")
                    .setContratado(new Parte("Empresa B", "22.222.222/0001-22"))
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Contratante obrigatório", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaContratoSemContratado() {
        try {
            ContratoBuilder builder = new ContratoBuilder();
            builder.setCodigo(1)
                    .setTitulo("Prestação de Serviços")
                    .setContratante(new Parte("Empresa A", "11.111.111/0001-11"))
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Contratado obrigatório", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaValorBaseNegativo() {
        try {
            ContratoBuilder builder = new ContratoBuilder();
            builder.setCodigo(1)
                    .setTitulo("Prestação de Serviços")
                    .setContratante(new Parte("Empresa A", "11.111.111/0001-11"))
                    .setContratado(new Parte("Empresa B", "22.222.222/0001-22"))
                    .setValorBase(-500.0)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Valor base não pode ser negativo", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaModeloNuloNoBuilder() throws CloneNotSupportedException {
        try {
            new ContratoBuilder(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Modelo de contrato inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarContratoValido() {
        Contrato contrato = new ContratoBuilder()
                .setCodigo(101)
                .setTitulo("Desenvolvimento de Software")
                .setContratante(new Parte("Tech Corp", "11.111.111/0001-11"))
                .setContratado(new Parte("Dev Studio", "22.222.222/0001-22"))
                .setValorBase(25000.0)
                .build();

        assertNotNull(contrato);
        assertEquals(101, contrato.getCodigo());
        assertEquals("Desenvolvimento de Software", contrato.getTitulo());
        assertEquals(25000.0, contrato.getValorBase());
        assertEquals(ContratoEstadoRascunho.getInstance(), contrato.getEstado());
    }

    @Test
    void deveConstruirNovoContratoAPartirDeModeloClonado() throws CloneNotSupportedException {
        Contrato modelo = new ContratoBuilder()
                .setCodigo(1)
                .setTitulo("Modelo NDA")
                .setContratante(new Parte("Empresa Matriz", "11.111.111/0001-11"))
                .setContratado(new Parte("Fornecedor Padrão", "00.000.000/0001-00"))
                .setValorBase(5000.0)
                .build();
        modelo.enviarParaRevisao();
        modelo.aprovar();
        modelo.assinar();

        Contrato novoContrato = new ContratoBuilder(modelo)
                .setCodigo(2)
                .setContratado(new Parte("Novo Parceiro", "33.333.333/0001-33"))
                .build();

        assertEquals(2, novoContrato.getCodigo());
        assertEquals("Modelo NDA", novoContrato.getTitulo());
        assertEquals("Novo Parceiro", novoContrato.getContratado().getNome());
        assertEquals("Fornecedor Padrão", modelo.getContratado().getNome());
        assertEquals(ContratoEstadoRascunho.getInstance(), novoContrato.getEstado());
        assertEquals(ContratoEstadoAssinado.getInstance(), modelo.getEstado());
    }
}