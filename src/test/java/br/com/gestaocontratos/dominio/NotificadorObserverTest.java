package br.com.gestaocontratos.dominio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificadorObserverTest {

    @Test
    void deveNotificarObservadorAoMudarEstado() {
        Contrato contrato = new ContratoBuilder()
                .setCodigo(10)
                .setTitulo("Contrato SaaS")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(3000.0)
                .build();

        NotificadorObserver notificador = new NotificadorObserver("Jurídico");
        notificador.acompanhar(contrato);

        contrato.aprovar();

        assertEquals(
                "Jurídico, atualização no Contrato{codigo=10, titulo='Contrato SaaS', estado=Aprovado} -> Aprovado",
                notificador.getUltimaNotificacao()
        );
    }

    @Test
    void deveNotificarObservadorAoRestaurarEstado() {
        Contrato contrato = new ContratoBuilder()
                .setCodigo(10)
                .setTitulo("Contrato SaaS")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(3000.0)
                .build();

        NotificadorObserver notificador = new NotificadorObserver("Financeiro");
        notificador.acompanhar(contrato);

        contrato.aprovar();
        contrato.restauraEstado(0);

        assertEquals(
                "Financeiro, atualização no Contrato{codigo=10, titulo='Contrato SaaS', estado=Rascunho} -> Restaurado para: Rascunho",
                notificador.getUltimaNotificacao()
        );
    }

    @Test
    void naoDeveNotificarObservadorNaoInscrito() {
        Contrato contrato = new Contrato();
        NotificadorObserver notificador = new NotificadorObserver("Diretoria");

        contrato.aprovar();

        assertNull(notificador.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarQuandoTransicaoForInvalida() {
        Contrato contrato = new Contrato();
        contrato.cancelar();

        NotificadorObserver notificador = new NotificadorObserver("Jurídico");
        notificador.acompanhar(contrato);

        contrato.aprovar();

        assertNull(notificador.getUltimaNotificacao());
    }
}