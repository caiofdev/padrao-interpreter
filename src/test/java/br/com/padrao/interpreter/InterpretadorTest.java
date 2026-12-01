package br.com.padrao.interpreter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Interpretador")
class InterpretadorTest {

    private final Interpretador interpretador = new Interpretador();
    private final Contexto contexto = new Contexto();

    @Nested
    @DisplayName("analisar - CC = 6")
    class Analisar {

        @Test
        @DisplayName("Caminho 1: expressão nula lança exceção")
        void deveLancarExcecaoParaExpressaoNula() {
            assertThrows(IllegalArgumentException.class, () -> interpretador.analisar(null));
        }

        @Test
        @DisplayName("Caminho 2: expressão em branco lança exceção")
        void deveLancarExcecaoParaExpressaoEmBranco() {
            assertThrows(IllegalArgumentException.class, () -> interpretador.analisar("   "));
        }

        @Test
        @DisplayName("Caminho 3: apenas terminal, sem operador, retorna terminal")
        void deveRetornarTerminalQuandoSemOperador() {
            assertInstanceOf(Numero.class, interpretador.analisar("5"));
        }

        @Test
        @DisplayName("Caminho 4: terminais e operador geram expressão não terminal")
        void deveRetornarNaoTerminalQuandoComOperador() {
            assertInstanceOf(Soma.class, interpretador.analisar("1 2 +"));
        }

        @Test
        @DisplayName("Caminho 5: sobra mais de um elemento na pilha lança exceção")
        void deveLancarExcecaoQuandoSobramOperandos() {
            assertThrows(IllegalArgumentException.class, () -> interpretador.analisar("1 2"));
        }

        @Test
        @DisplayName("Caminho 6: espaços extras são ignorados")
        void deveIgnorarEspacosExtras() {
            assertEquals(3, interpretador.analisar("  1   2  + ").interpretar(contexto));
        }
    }

    @Nested
    @DisplayName("criarOperacao - CC = 5")
    class CriarOperacao {

        @Test
        @DisplayName("Caminho 1: operandos insuficientes lança exceção")
        void deveLancarExcecaoComOperandosInsuficientes() {
            assertThrows(IllegalArgumentException.class, () -> interpretador.analisar("1 +"));
        }

        @Test
        @DisplayName("Caminho 2: operador + cria Soma")
        void deveCriarSoma() {
            assertInstanceOf(Soma.class, interpretador.analisar("4 2 +"));
        }

        @Test
        @DisplayName("Caminho 3: operador - cria Subtracao")
        void deveCriarSubtracao() {
            assertInstanceOf(Subtracao.class, interpretador.analisar("4 2 -"));
        }

        @Test
        @DisplayName("Caminho 4: operador * cria Multiplicacao")
        void deveCriarMultiplicacao() {
            assertInstanceOf(Multiplicacao.class, interpretador.analisar("4 2 *"));
        }

        @Test
        @DisplayName("Caminho 5: operador / cria Divisao")
        void deveCriarDivisao() {
            assertInstanceOf(Divisao.class, interpretador.analisar("4 2 /"));
        }
    }

    @Nested
    @DisplayName("criarTerminal - CC = 3")
    class CriarTerminal {

        @Test
        @DisplayName("Caminho 1: token numérico cria Numero")
        void deveCriarNumero() {
            assertInstanceOf(Numero.class, interpretador.analisar("-12"));
        }

        @Test
        @DisplayName("Caminho 2: token identificador cria Variavel")
        void deveCriarVariavel() {
            assertInstanceOf(Variavel.class, interpretador.analisar("idade"));
        }

        @Test
        @DisplayName("Caminho 3: token inválido lança exceção")
        void deveLancarExcecaoParaTokenInvalido() {
            assertThrows(IllegalArgumentException.class, () -> interpretador.analisar("1 @ +"));
        }
    }

    @Nested
    @DisplayName("ehOperador - CC = 3")
    class EhOperador {

        @Test
        @DisplayName("Caminho 1: token com mais de um caractere não é operador")
        void tokenLongoNaoEhOperador() {
            assertThrows(IllegalArgumentException.class, () -> interpretador.analisar("1 2 ++"));
        }

        @Test
        @DisplayName("Caminho 2: token de um caractere fora de +-*/ não é operador")
        void tokenCurtoNaoOperador() {
            assertInstanceOf(Variavel.class, interpretador.analisar("x"));
        }

        @Test
        @DisplayName("Caminho 3: token de um caractere em +-*/ é operador")
        void tokenCurtoOperador() {
            assertInstanceOf(Multiplicacao.class, interpretador.analisar("3 3 *"));
        }
    }

    @Nested
    @DisplayName("avaliar - CC = 1")
    class Avaliar {

        @Test
        @DisplayName("Caminho 1: analisa e interpreta expressão com variáveis")
        void deveAvaliarExpressaoCompleta() {
            contexto.atribuir("a", 10);
            contexto.atribuir("b", 4);

            assertEquals(12, interpretador.avaliar("a b - 2 *", contexto));
        }

        @Test
        @DisplayName("Propaga divisão por zero da árvore interpretada")
        void devePropagarDivisaoPorZero() {
            assertThrows(ArithmeticException.class, () -> interpretador.avaliar("8 0 /", contexto));
        }
    }
}
