package br.com.gestaocontratos.estrutura;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class InterpretadorExpressoesAritmeticas implements InterpretadorExpressao {

    private InterpretadorExpressao interpretadorInicial;

    public InterpretadorExpressoesAritmeticas(String contexto) {
        if (contexto == null || contexto.trim().isEmpty()) {
            throw new IllegalArgumentException("Expressão vazia");
        }

        Stack<InterpretadorExpressao> pilha = new Stack<>();
        List<String> elementos = Arrays.asList(contexto.trim().split("\\s+"));
        Iterator<String> iterator = elementos.iterator();

        while (iterator.hasNext()) {
            String elemento = iterator.next();
            if (elemento.matches("\\d+(\\.\\d+)?")) {
                pilha.push(new Numero(Double.parseDouble(elemento)));
            } else if (elemento.equals("+")) {
                if (!iterator.hasNext() || pilha.isEmpty()) {
                    throw new IllegalArgumentException("Expressão inválida");
                }
                Numero esquerda = (Numero) pilha.pop();
                Numero direita = new Numero(Double.parseDouble(iterator.next()));
                pilha.push(new Numero(new Adicao(esquerda, direita).interpretar()));
            } else if (elemento.equals("*")) {
                if (!iterator.hasNext() || pilha.isEmpty()) {
                    throw new IllegalArgumentException("Expressão inválida");
                }
                Numero esquerda = (Numero) pilha.pop();
                Numero direita = new Numero(Double.parseDouble(iterator.next()));
                pilha.push(new Numero(new Multiplicacao(esquerda, direita).interpretar()));
            } else {
                throw new IllegalArgumentException("Expressão com elemento inválido");
            }
        }
        interpretadorInicial = pilha.pop();
    }

    @Override
    public double interpretar() {
        return interpretadorInicial.interpretar();
    }
}