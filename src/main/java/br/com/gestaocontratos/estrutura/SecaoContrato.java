package br.com.gestaocontratos.estrutura;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SecaoContrato extends ElementoContrato implements Iterable<ElementoContrato> {

    private List<ElementoContrato> elementos = new ArrayList<>();

    public SecaoContrato(String titulo) {
        super(titulo);
    }

    public void adicionarElemento(ElementoContrato elemento) {
        this.elementos.add(elemento);
    }

    public List<ElementoContrato> getElementos() {
        return this.elementos;
    }

    @Override
    public String getDescricao() {
        StringBuilder saida = new StringBuilder();
        saida.append("Seção: ").append(getTitulo()).append("\n");
        for (ElementoContrato elemento : elementos) {
            saida.append("  ").append(elemento.getDescricao()).append("\n");
        }
        return saida.toString();
    }

    @Override
    public void aceitar(ContratoVisitor visitor) {
        visitor.visitarSecao(this);
    }

    @Override
    public Iterator<ElementoContrato> iterator() {
        return this.elementos.iterator();
    }

    @Override
    public SecaoContrato clone() throws CloneNotSupportedException {
        SecaoContrato clone = (SecaoContrato) super.clone();
        clone.elementos = new ArrayList<>();
        for (ElementoContrato elemento : this.elementos) {
            clone.elementos.add(elemento.clone());
        }
        return clone;
    }
}