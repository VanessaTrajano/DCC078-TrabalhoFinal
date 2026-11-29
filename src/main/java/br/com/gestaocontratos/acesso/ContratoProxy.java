package br.com.gestaocontratos.acesso;

import br.com.gestaocontratos.dominio.Contrato;

import java.util.List;

public class ContratoProxy implements IContrato {

    private Contrato contrato;
    private Integer codigo;

    public ContratoProxy(Integer codigo) {
        this.codigo = codigo;
    }

    private void carregarContrato() {
        if (this.contrato == null) {
            this.contrato = RepositorioContratos.getInstancia().getContrato(this.codigo);
            if (this.contrato == null) {
                throw new IllegalArgumentException("Contrato não encontrado");
            }
        }
    }

    @Override
    public List<String> obterDadosBasicos() {
        carregarContrato();
        return this.contrato.obterDadosBasicos();
    }

    @Override
    public double obterValorTotal(Usuario usuario) {
        if (usuario == null || !usuario.isAdministrador()) {
            throw new IllegalArgumentException("Usuário não autorizado");
        }
        carregarContrato();
        return this.contrato.obterValorTotal(usuario);
    }
}