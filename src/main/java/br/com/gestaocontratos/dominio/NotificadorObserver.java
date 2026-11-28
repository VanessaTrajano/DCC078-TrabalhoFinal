package br.com.gestaocontratos.dominio;

import java.util.Observable;
import java.util.Observer;

public class NotificadorObserver implements Observer {

    private String destinatario;
    private String ultimaNotificacao;

    public NotificadorObserver(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void acompanhar(Contrato contrato) {
        contrato.addObserver(this);
    }

    @Override
    public void update(Observable contrato, Object arg) {
        this.ultimaNotificacao = this.destinatario + ", atualização no " + contrato.toString() + " -> " + arg;
    }
}