package br.com.padrao.interpreter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Expressões terminais - Numero CC = 1, Variavel CC = 1")
class ExpressaoTerminalTest {

    @Test
    @DisplayName("Numero - Caminho 1: retorna o próprio valor")
    void numeroDeveRetornarSeuValor() {
        assertEquals(42, new Numero(42).interpretar(new Contexto()));
    }

    @Test
    @DisplayName("Variavel - Caminho 1: retorna o valor do contexto")
    void variavelDeveRetornarValorDoContexto() {
        Contexto contexto = new Contexto();
        contexto.atribuir("a", 7);

        assertEquals(7, new Variavel("a").interpretar(contexto));
    }

    @Test
    @DisplayName("Variavel - propaga exceção do contexto quando não definida")
    void variavelDevePropagarExcecaoQuandoNaoDefinida() {
        Variavel variavel = new Variavel("z");
        Contexto contexto = new Contexto();

        assertThrows(IllegalArgumentException.class, () -> variavel.interpretar(contexto));
    }
}
