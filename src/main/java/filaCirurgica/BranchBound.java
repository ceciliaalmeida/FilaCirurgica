package filaCirurgica;

import java.util.*;

public class BranchBound {





    // -------- ALGORITMO B&B --------

    public Resultado resolver(List<Cirurgia> itens, double cap) {

        int n = itens.size();
        PriorityQueue<No> fila =
                new PriorityQueue<>((a, b) -> Double.compare(b.limite, a.limite));

        No raiz = new No(n);
        raiz.limite = limite(raiz, itens, cap);
        fila.add(raiz);

        int melhor = 0;
        boolean[] melhorEsc = new boolean[n];
        double melhorHoras = 0;

        while (!fila.isEmpty()) {
            No no = fila.poll();

            if (no.limite <= melhor) continue;

            int idx = no.nivel + 1;
            if (idx >= n) continue;

            Cirurgia c = itens.get(idx);

            // incluir
            No com = new No(no);
            com.nivel = idx;
            com.horas += c.duracao;
            com.pontos += c.prioridade;
            com.escolhidos[idx] = true;

            if (com.horas <= cap) {
                if (com.pontos > melhor) {
                    melhor = com.pontos;
                    melhorEsc = com.escolhidos.clone();
                    melhorHoras = com.horas;
                }
                com.limite = limite(com, itens, cap);
                if (com.limite > melhor) fila.add(com);
            }

            // não incluir
            No sem = new No(no);
            sem.nivel = idx;
            sem.limite = limite(sem, itens, cap);
            if (sem.limite > melhor) fila.add(sem);
        }

        Resultado r = new Resultado();
        r.escolhidos = melhorEsc;
        r.pontos = melhor;
        r.horas = melhorHoras;
        return r;
    }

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
}