package org.example;

import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {
        PriorityQueue<Chamado> fila = new PriorityQueue<>();
        fila.add(new Chamado("Computador não liga", 5));
        fila.add(new Chamado("Erro no sistema", 4));
        fila.add(new Chamado("Troca de senha", 1));
        fila.add(new Chamado("Internet lenta", 3));
        fila.add(new Chamado("Instalação de software", 2));

        while (!fila.isEmpty()) {
            Chamado p = fila.poll();
            System.out.println(p.problema + " - prioridade: " + p.prioridade);
        }
    }
}