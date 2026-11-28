package br.com.gestaocontratos.dominio;

public class Parte implements Cloneable {
    private String nome;
    private String documento; // CPF ou CNPJ

    public Parte(String nome, String documento) {
        this.nome = nome;
        this.documento = documento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    @Override
    public Parte clone() throws CloneNotSupportedException {
        return (Parte) super.clone();
    }

    @Override
    public String toString() {
        return nome + " (" + documento + ")";
    }
}