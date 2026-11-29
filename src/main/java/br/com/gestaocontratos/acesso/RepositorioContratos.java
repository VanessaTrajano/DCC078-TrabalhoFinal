package br.com.gestaocontratos.acesso;

import br.com.gestaocontratos.dominio.Contrato;

import java.util.HashMap;
import java.util.Map;

public class RepositorioContratos {

    private static RepositorioContratos instancia = new RepositorioContratos();
    private Map<Integer, Contrato> contratos = new HashMap<>();

    private RepositorioContratos() {}

    public static RepositorioContratos getInstancia() {
        return instancia;
    }

    public Contrato getContrato(Integer codigo) {
        return contratos.get(codigo);
    }

    public void addContrato(Contrato contrato) {
        contratos.put(contrato.getCodigo(), contrato);
    }

    public void limpar() {
        contratos.clear();
    }
}