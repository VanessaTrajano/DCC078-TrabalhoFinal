package br.com.gestaocontratos.dominio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContratoBuilderTest {

    @Test
    void deveRetornarExcecaoParaContratoSemCodigo() {
        try {
            new ContratoBuilder()
                    .setTitulo("Prestação de Serviços")
                    .setContratante("Empresa A")
                    .setContratado("Empresa B")
                    .setValorBase(1000.0)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Código do contrato inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaContratoSemTitulo() {
        try {
            new ContratoBuilder()
                    .setCodigo(1)
                    .setContratante("Empresa A")
                    .setContratado("Empresa B")
                    .setValorBase(1000.0)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Título do contrato inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaContratoSemContratante() {
        try {
            new ContratoBuilder()
                    .setCodigo(1)
                    .setTitulo("Prestação de Serviços")
                    .setContratado("Empresa B")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Contratante obrigatório", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaContratoSemContratado() {
        try {
            new ContratoBuilder()
                    .setCodigo(1)
                    .setTitulo("Prestação de Serviços")
                    .setContratante("Empresa A")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Contratado obrigatório", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaValorBaseNegativo() {
        try {
            new ContratoBuilder()
                    .setCodigo(1)
                    .setTitulo("Prestação de Serviços")
                    .setContratante("Empresa A")
                    .setContratado("Empresa B")
                    .setValorBase(-100.0)
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Valor base não pode ser negativo", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaModeloNulo() throws CloneNotSupportedException {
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
                .setCodigo(1)
                .setTitulo("Desenvolvimento")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(5000.0)
                .build();

        assertNotNull(contrato);
    }

    @Test
    void deveConstruirContratoAPartirDeModeloClonado() throws CloneNotSupportedException {
        Contrato modelo = new ContratoBuilder()
                .setCodigo(1)
                .setTitulo("Modelo NDA")
                .setContratante("Matriz")
                .setContratado("Fornecedor Padrão")
                .setValorBase(2000.0)
                .build();

        Contrato novo = new ContratoBuilder(modelo)
                .setCodigo(2)
                .setContratado("Novo Parceiro")
                .build();

        assertEquals("Novo Parceiro", novo.getContratado());
    }
}