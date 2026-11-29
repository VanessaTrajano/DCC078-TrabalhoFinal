package br.com.gestaocontratos.operacoes;

public class AprovadorJuridico extends Aprovador {

    public AprovadorJuridico(Aprovador superior) {
        super(superior);
    }

    @Override
    public double getLimiteAprovacao() {
        return 10000.0;
    }

    @Override
    public String getCargo() {
        return "Jurídico";
    }
}