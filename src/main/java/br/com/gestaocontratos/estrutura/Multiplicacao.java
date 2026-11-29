package br.com.gestaocontratos.estrutura;

public class Multiplicacao implements InterpretadorExpressao {

    private double x;
    private double y;

    public Multiplicacao(Numero elementoEsquerda, Numero elementoDireita) {
        this.x = elementoEsquerda.interpretar();
        this.y = elementoDireita.interpretar();
    }

    @Override
    public double interpretar() {
        return x * y;
    }
}