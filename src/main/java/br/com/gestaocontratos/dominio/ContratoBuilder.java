package br.com.gestaocontratos.dominio;

import br.com.gestaocontratos.estrutura.SecaoContrato;
import br.com.gestaocontratos.operacoes.EstrategiaTributariaFactory;

public class ContratoBuilder {

    private Contrato contrato;

    public ContratoBuilder() {
        this.contrato = new Contrato();
    }

    public ContratoBuilder(Contrato modelo) throws CloneNotSupportedException {
        if (modelo == null) {
            throw new IllegalArgumentException("Modelo de contrato inválido");
        }
        this.contrato = modelo.clone();
    }

    public Contrato build() {
        if (contrato.getCodigo() <= 0) {
            throw new IllegalArgumentException("Código do contrato inválido");
        }
        if (contrato.getTitulo() == null || contrato.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("Título do contrato inválido");
        }
        if (contrato.getContratante() == null || contrato.getContratante().trim().isEmpty()) {
            throw new IllegalArgumentException("Contratante obrigatório");
        }
        if (contrato.getContratado() == null || contrato.getContratado().trim().isEmpty()) {
            throw new IllegalArgumentException("Contratado obrigatório");
        }
        if (contrato.getValorBase() < 0) {
            throw new IllegalArgumentException("Valor base não pode ser negativo");
        }
        return contrato;
    }

    public ContratoBuilder setCodigo(int codigo) {
        contrato.setCodigo(codigo);
        return this;
    }

    public ContratoBuilder setTitulo(String titulo) {
        contrato.setTitulo(titulo);
        return this;
    }

    public ContratoBuilder setContratante(String contratante) {
        contrato.setContratante(contratante);
        return this;
    }

    public ContratoBuilder setContratado(String contratado) {
        contrato.setContratado(contratado);
        return this;
    }

    public ContratoBuilder setValorBase(double valorBase) {
        contrato.setValorBase(valorBase);
        return this;
    }

    public ContratoBuilder setEstrutura(SecaoContrato estrutura) {
        contrato.setEstrutura(estrutura);
        return this;
    }

    public ContratoBuilder setEstrategiaTributaria(String nomeEstrategia) {
        contrato.setEstrategiaTributaria(EstrategiaTributariaFactory.obterEstrategia(nomeEstrategia));
        return this;
    }
}