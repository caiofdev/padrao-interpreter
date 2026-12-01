package br.com.padrao.interpreter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Contexto - obterValor CC = 2")
class ContextoTest {

    @Test
    @DisplayName("Caminho 1: variável definida retorna o valor")
    void deveRetornarValorDeVariavelDefinida() {
        Contexto contexto = new Contexto();
        contexto.atribuir("x", 10);

        assertEquals(10, contexto.obterValor("x"));
    }

    @Test
    @DisplayName("Caminho 2: variável não definida lança exceção")
    void deveLancarExcecaoParaVariavelNaoDefinida() {
        Contexto contexto = new Contexto();

        assertThrows(IllegalArgumentException.class, () -> contexto.obterValor("y"));
    }

    @Test
    @DisplayName("Reatribuição sobrescreve o valor anterior")
    void deveSobrescreverValorAoReatribuir() {
        Contexto contexto = new Contexto();
        contexto.atribuir("x", 1);
        contexto.atribuir("x", 2);

        assertEquals(2, contexto.obterValor("x"));
    }
}
