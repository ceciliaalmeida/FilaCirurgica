package filaCirurgica;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Mutirão Fila Zero – Otimizador de Cirurgias");

        double capacidade = lerDouble(sc, "Capacidade total (por padrão 200), mas caso deseje mudar: ", 200);
        int n = lerInt(sc, "Quantidade de cirurgias: ");

        List<Cirurgia> lista = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("\nCirurgia " + (i + 1));

            System.out.print("Nome: ");
            String nome = sc.nextLine().trim();
            if (nome.isEmpty()) nome = "Paciente " + (i + 1);

            double dur = lerDouble(sc, "Duração (horas): ");
            int pri = lerInt(sc, "Prioridade: ");

            lista.add(new Cirurgia(nome, dur, pri));
        }

        lista.sort((a, b) -> Double.compare(b.relacao, a.relacao));

        BranchBound bb = new BranchBound();
        Resultado r = bb.resolver(lista, capacidade);

        exibir(lista, r, capacidade);
    }

    private static void exibir(List<Cirurgia> lista,
                               Resultado r,
                               double capacidade) {

        System.out.println("\nCronograma Ótimo:");

        double usado = 0;
        int total = 0;

        for (int i = 0; i < lista.size(); i++) {
            if (r.escolhidos[i]) {
                Cirurgia c = lista.get(i);
                System.out.printf("- %s | %.1f h | prioridade %d%n",
                        c.nome, c.duracao, c.prioridade);

                usado += c.duracao;
                total += c.prioridade;
            }
        }

        System.out.printf("\nHoras totais: %.1f / %.1f%n", usado, capacidade);
        System.out.println("Prioridade total: " + total);
    }

    private static int lerInt(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Valor inválido.");
            }
        }
    }

    private static double lerDouble(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine().replace(",", "."));
            } catch (Exception e) {
                System.out.println("Número inválido.");
            }
        }
    }

    private static double lerDouble(Scanner sc, String msg, double padrao) {
        System.out.print(msg);
        String l = sc.nextLine();
        if (l.isBlank()) return padrao;
        try {
            return Double.parseDouble(l.replace(",", "."));
        } catch (Exception e) {
            return padrao;
        }
    }
}