package br.com.padrao.interpreter;

import java.util.ArrayDeque;
import java.util.Deque;

public class Interpretador {

    public Expressao analisar(String expressaoPosfixa) {
        if (expressaoPosfixa == null || expressaoPosfixa.isBlank()) {
            throw new IllegalArgumentException("Expressão vazia");
        }
        Deque<Expressao> pilha = new ArrayDeque<>();
        for (String token : expressaoPosfixa.trim().split("\\s+")) {
            if (ehOperador(token)) {
                pilha.push(criarOperacao(token, pilha));
            } else {
                pilha.push(criarTerminal(token));
            }
        }
        if (pilha.size() != 1) {
            throw new IllegalArgumentException("Expressão malformada");
        }
        return pilha.pop();
    }

    public int avaliar(String expressaoPosfixa, Contexto contexto) {
        return analisar(expressaoPosfixa).interpretar(contexto);
    }

    private boolean ehOperador(String token) {
        return token.length() == 1 && "+-*/".contains(token);
    }

    private Expressao criarOperacao(String operador, Deque<Expressao> pilha) {
        if (pilha.size() < 2) {
            throw new IllegalArgumentException("Operandos insuficientes para: " + operador);
        }
        Expressao direita = pilha.pop();
        Expressao esquerda = pilha.pop();
        return switch (operador) {
            case "+" -> new Soma(esquerda, direita);
            case "-" -> new Subtracao(esquerda, direita);
            case "*" -> new Multiplicacao(esquerda, direita);
            default -> new Divisao(esquerda, direita);
        };
    }

    private Expressao criarTerminal(String token) {
        if (token.matches("-?\\d+")) {
            return new Numero(Integer.parseInt(token));
        }
        if (token.matches("[a-zA-Z]\\w*")) {
            return new Variavel(token);
        }
        throw new IllegalArgumentException("Token inválido: " + token);
    }
}
