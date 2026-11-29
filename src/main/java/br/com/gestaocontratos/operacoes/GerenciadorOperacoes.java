package br.com.gestaocontratos.operacoes;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorOperacoes {

    private List<OperacaoContrato> operacoes = new ArrayList<>();

    public void executarOperacao(OperacaoContrato operacao) {
        this.operacoes.add(operacao);
        operacao.executar();
    }

    public void cancelarUltimaOperacao() {
        if (!operacoes.isEmpty()) {
            OperacaoContrato operacao = this.operacoes.get(this.operacoes.size() - 1);
            operacao.cancelar();
            this.operacoes.remove(this.operacoes.size() - 1);
        }
    }
}