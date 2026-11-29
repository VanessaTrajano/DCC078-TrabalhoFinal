package br.com.gestaocontratos.estrutura;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterpretadorExpressoesAritmeticasTest {

    @Test
    void deveCalcularAdicao() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("100 + 250");
        assertEquals(350.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularMultiplicacao() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("1000 * 0.15");
        assertEquals(150.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoCombinada() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("1000 * 0.10 + 50");
        assertEquals(150.0, interpretador.interpretar());
    }

    @Test
    void deveRetornarExcecaoExpressaoVazia() {
        try {
            new InterpretadorExpressoesAritmeticas("   ");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão vazia", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoElementoInvalido() {
        try {
            new InterpretadorExpressoesAritmeticas("10 ^ 2");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão com elemento inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoExpressaoInvalida() {
        try {
            new InterpretadorExpressoesAritmeticas("10 +");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }
}