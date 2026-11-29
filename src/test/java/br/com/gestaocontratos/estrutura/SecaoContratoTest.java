package br.com.gestaocontratos.estrutura;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SecaoContratoTest {

    @Test
    void deveRetornarDescricaoDaEstrutura() {
        TipoClausula tipo = TipoClausulaFactory.getTipoClausula("Multa", "Multa por atraso");
        SecaoContrato secao = new SecaoContrato("Geral");
        secao.adicionarElemento(new Clausula("Atraso", tipo, "valorBase * 0.10"));

        assertEquals(
                "Seção: Geral\n  Cláusula: Atraso [Multa] - Multa por atraso\n",
                secao.getDescricao()
        );
    }

    @Test
    void deveIterarSobreElementosDaSecao() {
        TipoClausula tipo = TipoClausulaFactory.getTipoClausula("Geral", "Texto padrão");
        SecaoContrato secao = new SecaoContrato("Principal");
        secao.adicionarElemento(new Clausula("C1", tipo, null));
        secao.adicionarElemento(new Clausula("C2", tipo, null));

        int quantidade = 0;
        for (ElementoContrato ignored : secao) {
            quantidade++;
        }

        assertEquals(2, quantidade);
    }

    @Test
    void deveClonarSecaoSemAfetarOriginal() throws CloneNotSupportedException {
        TipoClausula tipo = TipoClausulaFactory.getTipoClausula("Geral", "Texto padrão");
        SecaoContrato original = new SecaoContrato("Principal");
        original.adicionarElemento(new Clausula("C1", tipo, "100"));

        SecaoContrato clone = original.clone();
        clone.getElementos().get(0).setTitulo("C1 Alterada");

        assertEquals("C1", original.getElementos().get(0).getTitulo());
    }

    @Test
    void deveManterMesmoTipoClausulaAposClone() throws CloneNotSupportedException {
        TipoClausula tipo = TipoClausulaFactory.getTipoClausula("Sigilo", "Confidencial");
        Clausula original = new Clausula("NDA", tipo, null);
        Clausula clone = original.clone();

        assertSame(original.getTipo(), clone.getTipo());
    }
}