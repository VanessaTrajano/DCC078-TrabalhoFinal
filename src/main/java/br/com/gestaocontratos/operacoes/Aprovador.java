package br.com.gestaocontratos.operacoes;

import br.com.gestaocontratos.dominio.Contrato;

public abstract class Aprovador {

    protected Aprovador aprovadorSuperior;

    public Aprovador(Aprovador aprovadorSuperior) {
        this.aprovadorSuperior = aprovadorSuperior;
    }

    public abstract double getLimiteAprovacao();

    public abstract String getCargo();

    public String validar(Contrato contrato) {
        if (contrato.calcularValorTotal() <= getLimiteAprovacao()) {
            return "Aprovado por " + getCargo();
        }
        if (aprovadorSuperior != null) {
            return aprovadorSuperior.validar(contrato);
        }
        return null;
    }
}