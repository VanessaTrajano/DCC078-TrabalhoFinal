package br.com.gestaocontratos.operacoes;

public class AprovadorDiretoria extends Aprovador {

    public AprovadorDiretoria(Aprovador superior) {
        super(superior);
    }

    @Override
    public double getLimiteAprovacao() {
        return 50000.0;
    }

    @Override
    public String getCargo() {
        return "Diretoria";
    }
}