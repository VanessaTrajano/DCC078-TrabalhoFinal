package br.com.gestaocontratos.acesso;

import br.com.gestaocontratos.dominio.Contrato;
import br.com.gestaocontratos.dominio.ContratoBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RepositorioContratosTest {

    @BeforeEach
    void setUp() {
        RepositorioContratos.getInstancia().limpar();
    }

    @Test
    void deveRetornarMesmaInstanciaSingleton() {
        assertSame(RepositorioContratos.getInstancia(), RepositorioContratos.getInstancia());
    }

    @Test
    void deveArmazenarERecuperarContrato() {
        Contrato contrato = new ContratoBuilder()
                .setCodigo(1)
                .setTitulo("Contrato de Manutenção")
                .setContratante("Empresa A")
                .setContratado("Empresa B")
                .setValorBase(2000.0)
                .build();

        RepositorioContratos.getInstancia().addContrato(contrato);

        assertEquals(contrato, RepositorioContratos.getInstancia().getContrato(1));
    }

    @Test
    void deveRetornarNuloParaContratoInexistente() {
        assertNull(RepositorioContratos.getInstancia().getContrato(99));
    }
}