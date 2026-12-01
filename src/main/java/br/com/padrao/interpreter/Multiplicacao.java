package br.com.padrao.interpreter;

public class Multiplicacao extends ExpressaoBinaria {

    public Multiplicacao(Expressao esquerda, Expressao direita) {
        super(esquerda, direita);
    }

    @Override
    public int interpretar(Contexto contexto) {
        return esquerda.interpretar(contexto) * direita.interpretar(contexto);
    }
}
