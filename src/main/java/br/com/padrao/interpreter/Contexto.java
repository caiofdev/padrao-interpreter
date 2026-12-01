package br.com.padrao.interpreter;

import java.util.HashMap;
import java.util.Map;

public class Contexto {

    private final Map<String, Integer> variaveis = new HashMap<>();

    public void atribuir(String nome, int valor) {
        variaveis.put(nome, valor);
    }

    public int obterValor(String nome) {
        if (!variaveis.containsKey(nome)) {
            throw new IllegalArgumentException("Variável não definida: " + nome);
        }
        return variaveis.get(nome);
    }
}
