package br.com.gestaocontratos.operacoes;

import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CentralSetoresTest {

    private Contrato contrato;

    @BeforeEach
    void setUp() {
        contrato = new ContratoBuilder()
                .setCodigo(42)
                .setTitulo("Contrato Anual")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(5000.0)
                .build();
    }

    @Test
    void deveNotificarSetorFinanceiroNaAprovacao() {
        String retorno = CentralSetores.getInstancia().notificarAprovacao(contrato, "Aprovado por Jurídico");

        assertEquals(
                "Financeiro recebeu: Contrato 42 (Aprovado por Jurídico) liberado para faturamento",
                retorno
        );
    }

    @Test
    void deveRegistrarUltimoAvisoNoSetorFinanceiro() {
        CentralSetores.getInstancia().notificarAprovacao(contrato, "Aprovado por Diretoria");

        assertEquals(
                "Financeiro recebeu: Contrato 42 (Aprovado por Diretoria) liberado para faturamento",
                SetorFinanceiro.getInstancia().getUltimoAviso()
        );
    }

    @Test
    void deveNotificarSetorJuridicoNoCancelamento() {
        String retorno = CentralSetores.getInstancia().notificarCancelamento(contrato);

        assertEquals(
                "Jurídico recebeu: Contrato 42 cancelado para distrato",
                retorno
        );
    }

    @Test
    void deveRegistrarUltimoAvisoNoSetorJuridico() {
        CentralSetores.getInstancia().notificarCancelamento(contrato);

        assertEquals(
                "Jurídico recebeu: Contrato 42 cancelado para distrato",
                SetorJuridico.getInstancia().getUltimoAviso()
        );
    }
}