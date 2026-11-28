package br.com.gestaocontratos.dominio;

public class ContratoBuilder {

    private Contrato contrato;

    public ContratoBuilder() {
        this.contrato = new Contrato();
    }

    // Integração Builder + Prototype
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
        if (contrato.getContratante() == null) {
            throw new IllegalArgumentException("Contratante obrigatório");
        }
        if (contrato.getContratado() == null) {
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

    public ContratoBuilder setContratante(Parte contratante) {
        contrato.setContratante(contratante);
        return this;
    }

    public ContratoBuilder setContratado(Parte contratado) {
        contrato.setContratado(contratado);
        return this;
    }

    public ContratoBuilder setValorBase(double valorBase) {
        contrato.setValorBase(valorBase);
        return this;
    }
}