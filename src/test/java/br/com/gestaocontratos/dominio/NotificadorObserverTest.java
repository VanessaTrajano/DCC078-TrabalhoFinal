package br.com.gestaocontratos.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificadorObserverTest {

    private Contrato contrato;

    @BeforeEach
    void setUp() {
        contrato = new ContratoBuilder()
                .setCodigo(50)
                .setTitulo("Contrato de Locação")
                .setContratante(new Parte("Locador", "11.111.111/0001-11"))
                .setContratado(new Parte("Locatário", "22.222.222/0001-22"))
                .setValorBase(3000.0)
                .build();
    }

    @Test
    void deveNotificarDestinatarioAoMudarEstado() {
        NotificadorObserver notificador = new NotificadorObserver("Jurídico");
        notificador.acompanhar(contrato);

        contrato.enviarParaRevisao();

        assertEquals(
                "Jurídico, atualização no Contrato{codigo=50, titulo='Contrato de Locação', estado=Em Revisão} -> Em Revisão",
                notificador.getUltimaNotificacao()
        );
    }

    @Test
    void deveNotificarMultiplosDestinatarios() {
        NotificadorObserver juridico = new NotificadorObserver("Jurídico");
        NotificadorObserver financeiro = new NotificadorObserver("Financeiro");
        juridico.acompanhar(contrato);
        financeiro.acompanhar(contrato);

        contrato.enviarParaRevisao();

        assertEquals(
                "Jurídico, atualização no Contrato{codigo=50, titulo='Contrato de Locação', estado=Em Revisão} -> Em Revisão",
                juridico.getUltimaNotificacao()
        );
        assertEquals(
                "Financeiro, atualização no Contrato{codigo=50, titulo='Contrato de Locação', estado=Em Revisão} -> Em Revisão",
                financeiro.getUltimaNotificacao()
        );
    }

    @Test
    void naoDeveNotificarDestinatarioNaoInscrito() {
        NotificadorObserver diretoria = new NotificadorObserver("Diretoria");

        contrato.enviarParaRevisao();

        assertNull(diretoria.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarQuandoTransicaoForInvalida() {
        NotificadorObserver juridico = new NotificadorObserver("Jurídico");
        juridico.acompanhar(contrato);

        contrato.assinar();

        assertNull(juridico.getUltimaNotificacao());
    }
}