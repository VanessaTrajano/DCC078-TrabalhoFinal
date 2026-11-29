package br.com.gestaocontratos.operacoes;

import br.com.gestaocontratos.dominio.Contrato;

public class AprovarContratoCommand implements OperacaoContrato {

    private Contrato contrato;
    private Aprovador cadeiaAprovacao;
    private int indiceEstadoAnterior = -1;
    private boolean executado = false;
    private String retornoMediator;

    public AprovarContratoCommand(Contrato contrato, Aprovador cadeiaAprovacao) {
        this.contrato = contrato;
        this.cadeiaAprovacao = cadeiaAprovacao;
    }

    @Override
    public void executar() {
        String aprovacao = cadeiaAprovacao.validar(contrato);
        if (aprovacao != null) {
            int indiceAtual = contrato.getEstados().lastIndexOf(contrato.getEstado());
            if (contrato.aprovar()) {
                this.indiceEstadoAnterior = indiceAtual;
                this.executado = true;
                this.retornoMediator = CentralSetores.getInstancia().notificarAprovacao(contrato, aprovacao);
            }
        }
    }

    @Override
    public void cancelar() {
        if (executado) {
            contrato.restauraEstado(indiceEstadoAnterior);
            this.executado = false;
        }
    }

    public String getRetornoMediator() {
        return retornoMediator;
    }
}