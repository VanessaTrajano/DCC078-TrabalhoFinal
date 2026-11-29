package br.com.gestaocontratos.operacoes;

import br.com.gestaocontratos.dominio.Contrato;

public class CentralSetores {

    private static CentralSetores instancia = new CentralSetores();

    private CentralSetores() {}

    public static CentralSetores getInstancia() {
        return instancia;
    }

    public String notificarAprovacao(Contrato contrato, String responsavel) {
        return SetorFinanceiro.getInstancia().receberAviso(
                "Contrato " + contrato.getCodigo() + " (" + responsavel + ") liberado para faturamento"
        );
    }

    public String notificarCancelamento(Contrato contrato) {
        return SetorJuridico.getInstancia().receberAviso(
                "Contrato " + contrato.getCodigo() + " cancelado para distrato"
        );
    }
}