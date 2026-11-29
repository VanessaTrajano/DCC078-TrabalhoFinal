package br.com.gestaocontratos.operacoes;

import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AprovadorTest {

    private Aprovador cadeiaAprovacao;

    @BeforeEach
    void setUp() {
        Aprovador diretoria = new AprovadorDiretoria(null);
        cadeiaAprovacao = new AprovadorJuridico(diretoria);
    }

    @Test
    void deveAprovarPeloJuridicoDentroDoLimite() {
        Contrato contrato = new ContratoBuilder()
                .setCodigo(1)
                .setTitulo("Serviço Simples")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(8000.0)
                .setEstrategiaTributaria("IsentoImposto")
                .build();

        assertEquals("Aprovado por Jurídico", cadeiaAprovacao.validar(contrato));
    }

    @Test
    void deveEscalonarEAprovarPelaDiretoria() {
        Contrato contrato = new ContratoBuilder()
                .setCodigo(2)
                .setTitulo("Serviço Corporativo")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(25000.0)
                .setEstrategiaTributaria("IsentoImposto")
                .build();

        assertEquals("Aprovado por Diretoria", cadeiaAprovacao.validar(contrato));
    }

    @Test
    void deveRetornarNuloQuandoUltrapassarTodosOsLimites() {
        Contrato contrato = new ContratoBuilder()
                .setCodigo(3)
                .setTitulo("Contrato Global")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(60000.0)
                .setEstrategiaTributaria("IsentoImposto")
                .build();

        assertNull(cadeiaAprovacao.validar(contrato));
    }
}