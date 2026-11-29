package br.com.gestaocontratos.acesso;

import java.util.List;

public interface IContrato {
    List<String> obterDadosBasicos();
    double obterValorTotal(Usuario usuario);
}