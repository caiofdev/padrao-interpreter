package br.com.padrao.interpreter;

public class Variavel implements Expressao {

    private final String nome;

    public Variavel(String nome) {
        this.nome = nome;
    }

    @Override
    public int interpretar(Contexto contexto) {
        return contexto.obterValor(nome);
    }
}
