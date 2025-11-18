package filaCirurgica;

import java.util.*;

public class BranchBound {

    public Resultado resolver(List<Cirurgia> itens, double cap) {

        int n = itens.size();
        List<No> fila = new ArrayList<>();

        No raiz = new No(n);
        raiz.limite = limite(raiz, itens, cap);
        fila.add(raiz);

        int melhor = 0;
        boolean[] melhorEscolha = new boolean[n];
        double melhorHoras = 0;

        while (!fila.isEmpty()) {
            No no = fila.remove(0);
            if (no.limite <= melhor) continue;

            int indice = no.nivel + 1;
            if (indice >= n) continue;

            Cirurgia c = itens.get(indice);

            // incluir cirurgia
            No com = new No(no);
            com.nivel = indice;
            com.horas += c.duracao;
            com.pontos += c.prioridade;
            com.escolhidos[indice] = true;

            if (com.horas <= cap) {
                if (com.pontos > melhor) {
                    melhor = com.pontos;
                    melhorEscolha = com.escolhidos.clone();
                    melhorHoras = com.horas;
                }
                com.limite = limite(com, itens, cap);
                if (com.limite > melhor) adicionarOrdenado(fila, com);
            }

            // não incluir cirurgia
            No sem = new No(no);
            sem.nivel = indice;
            sem.limite = limite(sem, itens, cap);
            if (sem.limite > melhor) adicionarOrdenado(fila, sem);
        }

        Resultado r = new Resultado();
        r.escolhidos = melhorEscolha;
        r.pontos = melhor;
        r.horas = melhorHoras;
        return r;
    }

    // Calcula o limite superior para o nó
    private double limite(No no, List<Cirurgia> itens, double cap) {
        if (no.horas > cap) return 0;

        double lim = no.pontos;
        double soma = no.horas;
        int i = no.nivel + 1;

        while (i < itens.size() && soma + itens.get(i).duracao <= cap) {
            soma += itens.get(i).duracao;
            lim += itens.get(i).prioridade;
            i++;
        }

        if (i < itens.size() && soma < cap) {
            double resto = cap - soma;
            lim += itens.get(i).relacao * resto;
        }

        return lim;
    }

    // Adiciona o nó a lista mantendo ordenada por limite (maior primeiro)
    private void adicionarOrdenado(List<No> fila, No novoNo) {
        int i = 0;
        while (i < fila.size() && fila.get(i).limite > novoNo.limite) {
            i++;
        }
        fila.add(i, novoNo);
    }
}
