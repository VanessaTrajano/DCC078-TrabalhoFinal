package br.com.gestaocontratos;

import br.com.gestaocontratos.acesso.ContratoProxy;
import br.com.gestaocontratos.acesso.RepositorioContratos;
import br.com.gestaocontratos.acesso.Usuario;
import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoBuilder;
import br.com.gestaocontratos.estrutura.SecaoContrato;
import br.com.gestaocontratos.exportacao.FabricaExportacao;
import br.com.gestaocontratos.exportacao.ProcessadorPadrao;
import br.com.gestaocontratos.operacoes.Aprovador;
import br.com.gestaocontratos.operacoes.AprovadorDiretoria;
import br.com.gestaocontratos.operacoes.AprovadorJuridico;
import br.com.gestaocontratos.operacoes.AprovarContratoCommand;
import br.com.gestaocontratos.operacoes.GerenciadorOperacoes;

public class GestaoContratoFacade {

    private GerenciadorOperacoes gerenciadorOperacoes = new GerenciadorOperacoes();
    private Aprovador cadeiaAprovacao = new AprovadorJuridico(new AprovadorDiretoria(null));

    public Contrato cadastrarContrato(int codigo, String titulo, String contratante, String contratado,
                                      double valorBase, SecaoContrato estrutura, String nomeEstrategia) {
        Contrato contrato = new ContratoBuilder()
                .setCodigo(codigo)
                .setTitulo(titulo)
                .setContratante(contratante)
                .setContratado(contratado)
                .setValorBase(valorBase)
                .setEstrutura(estrutura)
                .setEstrategiaTributaria(nomeEstrategia)
                .build();

        RepositorioContratos.getInstancia().addContrato(contrato);
        return contrato;
    }

    public Contrato clonarECadastrarContrato(int codigoModelo, int novoCodigo, String novoContratado)
            throws CloneNotSupportedException {
        Contrato modelo = buscarContratoObrigatorio(codigoModelo);
        Contrato clone = new ContratoBuilder(modelo)
                .setCodigo(novoCodigo)
                .setContratado(novoContratado)
                .build();

        RepositorioContratos.getInstancia().addContrato(clone);
        return clone;
    }

    public double consultarValorTotal(int codigo, Usuario usuario) {
        return new ContratoProxy(codigo).obterValorTotal(usuario);
    }

    public String aprovarContrato(int codigo) {
        Contrato contrato = buscarContratoObrigatorio(codigo);
        AprovarContratoCommand comando = new AprovarContratoCommand(contrato, cadeiaAprovacao);
        gerenciadorOperacoes.executarOperacao(comando);
        return comando.getRetornoMediator();
    }

    public void desfazerUltimaOperacao() {
        gerenciadorOperacoes.cancelarUltimaOperacao();
    }

    public String exportarContrato(int codigo, FabricaExportacao fabrica) {
        Contrato contrato = buscarContratoObrigatorio(codigo);
        return new ProcessadorPadrao(fabrica).exportar(contrato);
    }

    private Contrato buscarContratoObrigatorio(int codigo) {
        Contrato contrato = RepositorioContratos.getInstancia().getContrato(codigo);
        if (contrato == null) {
            throw new IllegalArgumentException("Contrato não encontrado");
        }
        return contrato;
    }
}