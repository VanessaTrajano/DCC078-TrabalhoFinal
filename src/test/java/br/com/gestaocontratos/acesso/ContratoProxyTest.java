package br.com.gestaocontratos.acesso;

import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoBuilder;
import br.com.gestaocontratos.estrutura.Clausula;
import br.com.gestaocontratos.estrutura.SecaoContrato;
import br.com.gestaocontratos.estrutura.TipoClausula;
import br.com.gestaocontratos.estrutura.TipoClausulaFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ContratoProxyTest {

    @BeforeEach
    void setUp() {
        RepositorioContratos.getInstancia().limpar();

        TipoClausula tipo = TipoClausulaFactory.getTipoClausula("Taxa", "Taxa adicional");
        SecaoContrato secao = new SecaoContrato("Financeiro");
        secao.adicionarElemento(new Clausula("Adicional", tipo, "valorBase * 0.10"));

        Contrato contrato = new ContratoBuilder()
                .setCodigo(1)
                .setTitulo("Contrato de Locação")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(1000.0)
                .setEstrutura(secao)
                .setEstrategiaTributaria("ImpostoServicos")
                .build();

        RepositorioContratos.getInstancia().addContrato(contrato);
    }

    @Test
    void deveRetornarDadosBasicosDoContrato() {
        ContratoProxy proxy = new ContratoProxy(1);
        assertEquals(
                Arrays.asList("1", "Contrato de Locação", "Rascunho"),
                proxy.obterDadosBasicos()
        );
    }

    @Test
    void deveRetornarValorTotalParaAdministrador() {
        Usuario admin = new Usuario("Ana", true);
        ContratoProxy proxy = new ContratoProxy(1);

        // Subtotal: 1000 + 100 = 1100 | Imposto (5%): 55 | Total: 1155
        assertEquals(1155.0, proxy.obterValorTotal(admin));
    }

    @Test
    void deveRetornarExcecaoParaUsuarioNaoAutorizado() {
        try {
            Usuario usuarioComum = new Usuario("Carlos", false);
            ContratoProxy proxy = new ContratoProxy(1);
            proxy.obterValorTotal(usuarioComum);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Usuário não autorizado", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaUsuarioNulo() {
        try {
            ContratoProxy proxy = new ContratoProxy(1);
            proxy.obterValorTotal(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Usuário não autorizado", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaContratoNaoEncontradoNosDadosBasicos() {
        try {
            ContratoProxy proxy = new ContratoProxy(99);
            proxy.obterDadosBasicos();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Contrato não encontrado", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaContratoNaoEncontradoNoValorTotal() {
        try {
            Usuario admin = new Usuario("Ana", true);
            ContratoProxy proxy = new ContratoProxy(99);
            proxy.obterValorTotal(admin);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Contrato não encontrado", e.getMessage());
        }
    }
}