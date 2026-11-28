package br.com.gestaocontratos.dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

public class AuditorObserver implements Observer {

    private List<String> historicoLogs = new ArrayList<>();

    public void monitorar(Contrato contrato) {
        contrato.addObserver(this);
    }

    public List<String> getHistoricoLogs() {
        return this.historicoLogs;
    }

    public String getUltimoLog() {
        if (historicoLogs.isEmpty()) {
            return null;
        }
        return historicoLogs.get(historicoLogs.size() - 1);
    }

    @Override
    public void update(Observable contrato, Object arg) {
        this.historicoLogs.add("[AUDITORIA] " + contrato.toString() + " | Evento: " + arg);
    }
}