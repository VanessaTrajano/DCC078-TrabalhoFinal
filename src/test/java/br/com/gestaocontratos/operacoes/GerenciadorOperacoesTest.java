package br.com.gestaocontratos.operacoes;

import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoBuilder;
import br.com.gestaocontratos.dominio.ContratoEstadoAprovado;
import br.com.gestaocontratos.dominio.ContratoEstadoCancelado;
import br.com.gestaocontratos.dominio.ContratoEstadoRascunho;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GerenciadorOperacoesTest {

    private GerenciadorOperacoes gerenciador;
    private Aprovador cadeiaAprovacao;
    private Contrato contrato;

    @BeforeEach
    void setUp() {
        gerenciador = new GerenciadorOperacoes();
        cadeiaAprovacao = new AprovadorJuridico(new AprovadorDiretoria(null));
        contrato = new ContratoBuilder()
                .setCodigo(10)
                .setTitulo("Contrato de Suporte")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(5000.0)
                .setEstrategiaTributaria("IsentoImposto")
                .build();
    }

    @Test
    void deveExecutarComandoDeAprovacao() {
        OperacaoContrato aprovacao = new AprovarContratoCommand(contrato, cadeiaAprovacao);
        gerenciador.executarOperacao(aprovacao);

        assertEquals(ContratoEstadoAprovado.getInstance(), contrato.getEstado());
    }

    @Test
    void deveNotificarMediatorAoAprovarViaComando() {
        AprovarContratoCommand aprovacao = new AprovarContratoCommand(contrato, cadeiaAprovacao);
        gerenciador.executarOperacao(aprovacao);

        assertEquals(
                "Financeiro recebeu: Contrato 10 (Aprovado por Jurídico) liberado para faturamento",
                aprovacao.getRetornoMediator()
        );
    }

    @Test
    void naoDeveAprovarQuandoValorExcederAlcada() {
        contrato.setValorBase(80000.0);
        OperacaoContrato aprovacao = new AprovarContratoCommand(contrato, cadeiaAprovacao);
        gerenciador.executarOperacao(aprovacao);

        assertEquals(ContratoEstadoRascunho.getInstance(), contrato.getEstado());
    }

    @Test
    void deveDesfazerAprovacaoViaMemento() {
        OperacaoContrato aprovacao = new AprovarContratoCommand(contrato, cadeiaAprovacao);
        gerenciador.executarOperacao(aprovacao);
        gerenciador.cancelarUltimaOperacao();

        assertEquals(ContratoEstadoRascunho.getInstance(), contrato.getEstado());
    }

    @Test
    void deveExecutarComandoDeCancelamento() {
        OperacaoContrato cancelamento = new CancelarContratoCommand(contrato);
        gerenciador.executarOperacao(cancelamento);

        assertEquals(ContratoEstadoCancelado.getInstance(), contrato.getEstado());
    }

    @Test
    void deveNotificarMediatorAoCancelarViaComando() {
        CancelarContratoCommand cancelamento = new CancelarContratoCommand(contrato);
        gerenciador.executarOperacao(cancelamento);

        assertEquals(
                "Jurídico recebeu: Contrato 10 cancelado para distrato",
                cancelamento.getRetornoMediator()
        );
    }

    @Test
    void deveDesfazerCancelamentoRestaurandoEstadoAprovado() {
        OperacaoContrato aprovacao = new AprovarContratoCommand(contrato, cadeiaAprovacao);
        OperacaoContrato cancelamento = new CancelarContratoCommand(contrato);

        gerenciador.executarOperacao(aprovacao);
        gerenciador.executarOperacao(cancelamento);
        gerenciador.cancelarUltimaOperacao();

        assertEquals(ContratoEstadoAprovado.getInstance(), contrato.getEstado());
    }
}