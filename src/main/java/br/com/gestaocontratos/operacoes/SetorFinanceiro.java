package br.com.gestaocontratos.operacoes;

public class SetorFinanceiro implements Setor {

    private static SetorFinanceiro instancia = new SetorFinanceiro();
    private String ultimoAviso;

    private SetorFinanceiro() {}

    public static SetorFinanceiro getInstancia() {
        return instancia;
    }

    @Override
    public String receberAviso(String mensagem) {
        this.ultimoAviso = "Financeiro recebeu: " + mensagem;
        return this.ultimoAviso;
    }

    @Override
    public String getUltimoAviso() {
        return this.ultimoAviso;
    }
}