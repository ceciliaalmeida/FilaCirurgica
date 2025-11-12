package filaCirurgica;

public class No {
    int nivel;
    double horas;
    int pontos;
    double limite;
    boolean[] escolhidos;

    public No(int n) {
        nivel = -1;
        horas = 0;
        pontos = 0;
        limite = 0;
        escolhidos = new boolean[n];
    }

    public No(No o) {
        nivel = o.nivel;
        horas = o.horas;
        pontos = o.pontos;
        limite = o.limite;
        escolhidos = o.escolhidos.clone();
    }
}