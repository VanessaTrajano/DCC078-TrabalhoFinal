package br.com.gestaocontratos.estrutura;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculoFinanceiroVisitorTest {

    @Test
    void deveCalcularValorTotalComClausulasEmSubsecoes() {
        TipoClausula tipoTaxa = TipoClausulaFactory.getTipoClausula("Taxa", "Taxa adicional");

        SecaoContrato raiz = new SecaoContrato("Contrato");
        raiz.adicionarElemento(new Clausula("Taxa Administrativa", tipoTaxa, "valorBase * 0.10 + 50"));

        SecaoContrato subsecao = new SecaoContrato("Penalidades");
        subsecao.adicionarElemento(new Clausula("Seguro", tipoTaxa, "valorBase * 0.05"));
        subsecao.adicionarElemento(new Clausula("Informativa", tipoTaxa, null));
        raiz.adicionarElemento(subsecao);

        CalculoFinanceiroVisitor visitor = new CalculoFinanceiroVisitor(1000.0);

        assertEquals(1200.0, visitor.calcularTotal(raiz));
    }

    @Test
    void deveRetornarValorBaseQuandoNaoHouverEstrutura() {
        CalculoFinanceiroVisitor visitor = new CalculoFinanceiroVisitor(1000.0);
        assertEquals(1000.0, visitor.calcularTotal(null));
    }
}