package br.com.gestaocontratos.exportacao;

import br.com.gestaocontratos.dominio.Contrato;

import java.util.Locale;

public class DocumentoServico extends DocumentoContratual {

    public DocumentoServico(Contrato contrato, FormatadorSaida formatador) {
        super(contrato, formatador);
    }

    @Override
    public String gerarConteudo() {
        String corpo = String.format(
                Locale.US,
                "Partes: %s e %s | Total: R$ %.2f",
                contrato.getContratante(),
                contrato.getContratado(),
                contrato.calcularValorTotal()
        );
        return formatador.formatar(contrato.getTitulo(), corpo);
    }
}