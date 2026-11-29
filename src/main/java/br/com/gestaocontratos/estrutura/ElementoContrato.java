package br.com.gestaocontratos.estrutura;

public abstract class ElementoContrato implements Cloneable {

    private String titulo;

    public ElementoContrato(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public abstract String getDescricao();

    public abstract void aceitar(ContratoVisitor visitor);

    @Override
    public ElementoContrato clone() throws CloneNotSupportedException {
        return (ElementoContrato) super.clone();
    }
}