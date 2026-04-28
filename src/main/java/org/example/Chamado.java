package org.example;

public class Chamado implements Comparable<Chamado>{

    String problema;
    int prioridade;

    public Chamado(String problema, int prioridade){
        this.problema = problema;
        this.prioridade = prioridade;
    }

    @Override
    public int compareTo(Chamado outro) {
        return outro.prioridade - this.prioridade;
    }
}
