package br.com.padrao.interpreter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Expressões não terminais - Soma, Subtracao, Multiplicacao CC = 1, Divisao CC = 2")
class ExpressaoNaoTerminalTest {

    private final Contexto contexto = new Contexto();

    @Test
    @DisplayName("Soma - Caminho 1: soma os operandos")
    void deveSomar() {
        assertEquals(8, new Soma(new Numero(5), new Numero(3)).interpretar(contexto));
    }

    @Test
    @DisplayName("Subtracao - Caminho 1: subtrai os operandos")
    void deveSubtrair() {
        assertEquals(2, new Subtracao(new Numero(5), new Numero(3)).interpretar(contexto));
    }

    @Test
    @DisplayName("Multiplicacao - Caminho 1: multiplica os operandos")
    void deveMultiplicar() {
        assertEquals(15, new Multiplicacao(new Numero(5), new Numero(3)).interpretar(contexto));
    }

    @Test
    @DisplayName("Divisao - Caminho 1: divisor diferente de zero divide os operandos")
    void deveDividir() {
        assertEquals(3, new Divisao(new Numero(9), new Numero(3)).interpretar(contexto));
    }

    @Test
    @DisplayName("Divisao - Caminho 2: divisor igual a zero lança exceção")
    void deveLancarExcecaoAoDividirPorZero() {
        Divisao divisao = new Divisao(new Numero(9), new Numero(0));

        assertThrows(ArithmeticException.class, () -> divisao.interpretar(contexto));
    }

    @Test
    @DisplayName("Composição: (a + 2) * (b - 1) com variáveis")
    void deveInterpretarArvoreComposta() {
        contexto.atribuir("a", 3);
        contexto.atribuir("b", 4);
        Expressao expressao = new Multiplicacao(
                new Soma(new Variavel("a"), new Numero(2)),
                new Subtracao(new Variavel("b"), new Numero(1)));

        assertEquals(15, expressao.interpretar(contexto));
    }
}
