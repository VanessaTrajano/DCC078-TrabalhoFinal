package br.com.gestaocontratos.operacoes;

public class ImpostoServicos implements EstrategiaTributaria {

    @Override
    public double calcularImposto(double valor) {
        return valor * 0.05;
    }
}