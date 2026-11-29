package br.com.gestaocontratos.estrutura;

public class CalculoFinanceiroVisitor implements ContratoVisitor {

    private double valorBase;
    private double totalAdicionais;

    public CalculoFinanceiroVisitor(double valorBase) {
        this.valorBase = valorBase;
    }

    public double calcularTotal(SecaoContrato estrutura) {
        this.totalAdicionais = 0.0;
        if (estrutura != null) {
            estrutura.aceitar(this);
        }
        return this.valorBase + this.totalAdicionais;
    }

    @Override
    public void visitarSecao(SecaoContrato secao) {
        for (ElementoContrato elemento : secao) {
            elemento.aceitar(this);
        }
    }

    @Override
    public void visitarClausula(Clausula clausula) {
        this.totalAdicionais += clausula.calcularValor(this.valorBase);
    }
}