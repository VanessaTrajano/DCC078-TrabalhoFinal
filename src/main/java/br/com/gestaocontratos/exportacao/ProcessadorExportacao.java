package br.com.gestaocontratos.exportacao;

import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoEstadoAprovado;

public abstract class ProcessadorExportacao {

    private FabricaExportacao fabrica;

    public ProcessadorExportacao(FabricaExportacao fabrica) {
        this.fabrica = fabrica;
    }

    public final String exportar(Contrato contrato) {
        validarContrato(contrato);
        DocumentoExportavel documento = criarDocumento(contrato, fabrica.criarFormatador());
        documento = aplicarDecoradores(documento);
        return fabrica.criarProvedorAssinatura().assinar(documento.gerarConteudo());
    }

    private void validarContrato(Contrato contrato) {
        if (contrato == null) {
            throw new IllegalArgumentException("Contrato inválido");
        }
        if (!ContratoEstadoAprovado.getInstance().equals(contrato.getEstado())) {
            throw new IllegalArgumentException("Apenas contratos aprovados podem ser exportados");
        }
    }

    protected abstract DocumentoExportavel criarDocumento(Contrato contrato, FormatadorSaida formatador);

    protected abstract DocumentoExportavel aplicarDecoradores(DocumentoExportavel documento);
}