package br.com.gestaocontratos.operacoes;

public class IsentoImposto implements EstrategiaTributaria {

    @Override
    public double calcularImposto(double valor) {
        return 0.0;
    }
}