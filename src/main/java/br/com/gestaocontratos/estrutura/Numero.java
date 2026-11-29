package br.com.gestaocontratos.estrutura;

public class Numero implements InterpretadorExpressao {

    private double numero;

    public Numero(double numero) {
        this.numero = numero;
    }

    @Override
    public double interpretar() {
        return numero;
    }
}