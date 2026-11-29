package br.com.gestaocontratos.operacoes;

import br.com.gestaocontratos.dominio.Contrato;

public class CancelarContratoCommand implements OperacaoContrato {

    private Contrato contrato;
    private int indiceEstadoAnterior = -1;
    private boolean executado = false;
    private String retornoMediator;

    public CancelarContratoCommand(Contrato contrato) {
        this.contrato = contrato;
    }

    @Override
    public void executar() {
        int indiceAtual = contrato.getEstados().lastIndexOf(contrato.getEstado());
        if (contrato.cancelar()) {
            this.indiceEstadoAnterior = indiceAtual;
            this.executado = true;
            this.retornoMediator = CentralSetores.getInstancia().notificarCancelamento(contrato);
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