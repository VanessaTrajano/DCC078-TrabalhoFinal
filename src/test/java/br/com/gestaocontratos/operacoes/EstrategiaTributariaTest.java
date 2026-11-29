package br.com.gestaocontratos.operacoes;

import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoBuilder;
import br.com.gestaocontratos.estrutura.Clausula;
import br.com.gestaocontratos.estrutura.SecaoContrato;
import br.com.gestaocontratos.estrutura.TipoClausula;
import br.com.gestaocontratos.estrutura.TipoClausulaFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstrategiaTributariaTest {

    @Test
    void deveRetornarExcecaoParaEstrategiaInexistente() {
        try {
            EstrategiaTributariaFactory.obterEstrategia("ImpostoInexistente");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Estratégia inexistente", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaEstrategiaInvalida() {
        try {
            EstrategiaTributariaFactory.obterEstrategia("GerenciadorOperacoes");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Estratégia inválida", e.getMessage());
        }
    }

    @Test
    void deveCalcularImpostoDeServicos() {
        EstrategiaTributaria estrategia = EstrategiaTributariaFactory.obterEstrategia("ImpostoServicos");
        assertEquals(50.0, estrategia.calcularImposto(1000.0));
    }

    @Test
    void deveCalcularIsencaoDeImposto() {
        EstrategiaTributaria estrategia = EstrategiaTributariaFactory.obterEstrategia("IsentoImposto");
        assertEquals(0.0, estrategia.calcularImposto(1000.0));
    }

    @Test
    void deveCalcularValorTotalDoContratoComClausulasEImposto() {
        TipoClausula tipo = TipoClausulaFactory.getTipoClausula("Taxa", "Taxa adicional");
        SecaoContrato secao = new SecaoContrato("Financeiro");
        secao.adicionarElemento(new Clausula("Adicional", tipo, "valorBase * 0.10"));

        Contrato contrato = new ContratoBuilder()
                .setCodigo(1)
                .setTitulo("Prestação de Serviços")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(1000.0)
                .setEstrutura(secao)
                .setEstrategiaTributaria("ImpostoServicos")
                .build();

        // Subtotal: 1000 + 100 = 1100 | Imposto (5%): 55 | Total: 1155
        assertEquals(1155.0, contrato.calcularValorTotal());
    }
}