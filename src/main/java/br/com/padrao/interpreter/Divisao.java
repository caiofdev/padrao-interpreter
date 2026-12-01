package br.com.padrao.interpreter;

public class Divisao extends ExpressaoBinaria {

    public Divisao(Expressao esquerda, Expressao direita) {
        super(esquerda, direita);
    }

    @Override
    public int interpretar(Contexto contexto) {
        int divisor = direita.interpretar(contexto);
        if (divisor == 0) {
            throw new ArithmeticException("Divisão por zero");
        }
        return esquerda.interpretar(contexto) / divisor;
    }
}
