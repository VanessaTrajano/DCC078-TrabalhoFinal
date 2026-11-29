package br.com.gestaocontratos.operacoes;

public class SetorJuridico implements Setor {

    private static SetorJuridico instancia = new SetorJuridico();
    private String ultimoAviso;

    private SetorJuridico() {}

    public static SetorJuridico getInstancia() {
        return instancia;
    }

    @Override
    public String receberAviso(String mensagem) {
        this.ultimoAviso = "Jurídico recebeu: " + mensagem;
        return this.ultimoAviso;
    }

    @Override
    public String getUltimoAviso() {
        return this.ultimoAviso;
    }
}