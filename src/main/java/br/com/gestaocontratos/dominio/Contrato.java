package br.com.gestaocontratos.dominio;

import br.com.gestaocontratos.estrutura.SecaoContrato;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import br.com.gestaocontratos.estrutura.CalculoFinanceiroVisitor;
import br.com.gestaocontratos.operacoes.EstrategiaTributaria;
import br.com.gestaocontratos.acesso.IContrato;
import br.com.gestaocontratos.acesso.Usuario;
import java.util.Arrays;

public class Contrato extends Observable implements Cloneable, IContrato {

    private int codigo;
    private String titulo;
    private String contratante;
    private String contratado;
    private double valorBase;
    private SecaoContrato estrutura;
    private ContratoEstado estado;
    private List<ContratoEstado> memento = new ArrayList<>();
    private EstrategiaTributaria estrategiaTributaria;

    public Contrato() {
        this.estado = ContratoEstadoRascunho.getInstance();
        this.memento.add(this.estado);
    }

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

    public boolean aprovar() {
        return estado.aprovar(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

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

    @Override
    public Contrato clone() throws CloneNotSupportedException {
        Contrato contratoClone = (Contrato) super.clone();
        if (this.estrutura != null) {
            contratoClone.estrutura = this.estrutura.clone();
        }
        contratoClone.estado = ContratoEstadoRascunho.getInstance();
        contratoClone.memento = new ArrayList<>();
        contratoClone.memento.add(contratoClone.estado);
        return contratoClone;
    }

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

    public String getContratante() {
        return contratante;
    }

    public void setContratante(String contratante) {
        this.contratante = contratante;
    }

    public String getContratado() {
        return contratado;
    }

    public void setContratado(String contratado) {
        this.contratado = contratado;
    }

    public double getValorBase() {
        return valorBase;
    }

    public void setValorBase(double valorBase) {
        this.valorBase = valorBase;
    }

    public SecaoContrato getEstrutura() {
        return estrutura;
    }

    public void setEstrutura(SecaoContrato estrutura) {
        this.estrutura = estrutura;
    }

    public EstrategiaTributaria getEstrategiaTributaria() {
        return estrategiaTributaria;
    }

    public void setEstrategiaTributaria(EstrategiaTributaria estrategiaTributaria) {
        this.estrategiaTributaria = estrategiaTributaria;
    }

    public double calcularValorTotal() {
        double subtotal = new CalculoFinanceiroVisitor(this.valorBase).calcularTotal(this.estrutura);
        double imposto = (estrategiaTributaria != null) ? estrategiaTributaria.calcularImposto(subtotal) : 0.0;
        return subtotal + imposto;
    }

    @Override
    public String toString() {
        return "Contrato{" +
                "codigo=" + codigo +
                ", titulo='" + titulo + '\'' +
                ", estado=" + estado.getEstado() +
                '}';
    }

    @Override
    public List<String> obterDadosBasicos() {
        return Arrays.asList(String.valueOf(this.codigo), this.titulo, this.getNomeEstado());
    }

    @Override
    public double obterValorTotal(Usuario usuario) {
        return this.calcularValorTotal();
    }
}