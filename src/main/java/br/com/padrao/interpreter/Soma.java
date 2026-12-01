package br.com.padrao.interpreter;

public class Soma extends ExpressaoBinaria {

    public Soma(Expressao esquerda, Expressao direita) {
        super(esquerda, direita);
    }

    @Override
    public int interpretar(Contexto contexto) {
        return esquerda.interpretar(contexto) + direita.interpretar(contexto);
    }
}
