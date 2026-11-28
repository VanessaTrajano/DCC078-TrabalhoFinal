package br.com.gestaocontratos.dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

public class Contrato extends Observable implements Cloneable {

    private int codigo;
    private String titulo;
    private Parte contratante;
    private Parte contratado;
    private double valorBase;
    private ContratoEstado estado;
    private List<ContratoEstado> memento = new ArrayList<>();

    public Contrato() {
        this.estado = ContratoEstadoRascunho.getInstance();
        this.memento.add(this.estado);
    }

    // --- Controle de Estado (State + Memento + Observer) ---

    public ContratoEstado getEstado() {
        return this.estado;
    }

    public String getNomeEstado() {
        return this.estado.getEstado();
    }

    public void setEstado(ContratoEstado estado) {
        this.estado = estado;
        this.memento.add(this.estado);
        setChanged();
        notifyObservers(this.estado.getEstado());
    }

    public boolean enviarParaRevisao() {
        return estado.enviarParaRevisao(this);
    }

    public boolean aprovar() {
        return estado.aprovar(this);
    }

    public boolean assinar() {
        return estado.assinar(this);
    }

    public boolean retornarParaRascunho() {
        return estado.retornarParaRascunho(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

    // --- Histórico (Memento) ---

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.memento.size() - 1) {
            throw new IllegalArgumentException("Índice inválido");
        }
        this.estado = this.memento.get(indice);
        setChanged();
        notifyObservers("Restaurado para: " + this.estado.getEstado());
    }

    public List<ContratoEstado> getEstados() {
        return this.memento;
    }

    // --- Clonagem (Prototype) ---

    @Override
    public Contrato clone() throws CloneNotSupportedException {
        Contrato contratoClone = (Contrato) super.clone();
        if (this.contratante != null) {
            contratoClone.contratante = this.contratante.clone();
        }
        if (this.contratado != null) {
            contratoClone.contratado = this.contratado.clone();
        }
        // Novo contrato clonado nasce como Rascunho e com histórico próprio
        contratoClone.estado = ContratoEstadoRascunho.getInstance();
        contratoClone.memento = new ArrayList<>();
        contratoClone.memento.add(contratoClone.estado);
        return contratoClone;
    }

    // --- Getters e Setters ---

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Parte getContratante() {
        return contratante;
    }

    public void setContratante(Parte contratante) {
        this.contratante = contratante;
    }

    public Parte getContratado() {
        return contratado;
    }

    public void setContratado(Parte contratado) {
        this.contratado = contratado;
    }

    public double getValorBase() {
        return valorBase;
    }

    public void setValorBase(double valorBase) {
        this.valorBase = valorBase;
    }

    @Override
    public String toString() {
        return "Contrato{" +
                "codigo=" + codigo +
                ", titulo='" + titulo + '\'' +
                ", estado=" + estado.getEstado() +
                '}';
    }
}