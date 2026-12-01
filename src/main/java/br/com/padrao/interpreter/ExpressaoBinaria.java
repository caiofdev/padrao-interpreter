package br.com.padrao.interpreter;

public abstract class ExpressaoBinaria implements Expressao {

    protected final Expressao esquerda;
    protected final Expressao direita;

    protected ExpressaoBinaria(Expressao esquerda, Expressao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }
}
