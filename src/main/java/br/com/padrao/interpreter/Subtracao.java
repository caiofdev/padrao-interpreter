package br.com.padrao.interpreter;

public class Subtracao extends ExpressaoBinaria {

    public Subtracao(Expressao esquerda, Expressao direita) {
        super(esquerda, direita);
    }

    @Override
    public int interpretar(Contexto contexto) {
        return esquerda.interpretar(contexto) - direita.interpretar(contexto);
    }
}
