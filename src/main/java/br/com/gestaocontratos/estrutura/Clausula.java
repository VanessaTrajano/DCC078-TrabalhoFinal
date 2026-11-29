package br.com.gestaocontratos.estrutura;

public class Clausula extends ElementoContrato {

    private TipoClausula tipo;
    private String formulaFinanceira;

    public Clausula(String titulo, TipoClausula tipo, String formulaFinanceira) {
        super(titulo);
        this.tipo = tipo;
        this.formulaFinanceira = formulaFinanceira;
    }

    public TipoClausula getTipo() {
        return tipo;
    }

    public String getFormulaFinanceira() {
        return formulaFinanceira;
    }

    public void setFormulaFinanceira(String formulaFinanceira) {
        this.formulaFinanceira = formulaFinanceira;
    }

    public double calcularValor(double valorBase) {
        if (formulaFinanceira == null || formulaFinanceira.trim().isEmpty()) {
            return 0.0;
        }
        String expressao = formulaFinanceira.replace("valorBase", String.valueOf(valorBase));
        return new InterpretadorExpressoesAritmeticas(expressao).interpretar();
    }

    @Override
    public String getDescricao() {
        return "Cláusula: " + getTitulo() + " [" + tipo.getNome() + "] - " + tipo.getTextoPadrao();
    }

    @Override
    public void aceitar(ContratoVisitor visitor) {
        visitor.visitarClausula(this);
    }

    @Override
    public Clausula clone() throws CloneNotSupportedException {
        return (Clausula) super.clone();
    }
}