package filaCirurgica;

public class Cirurgia {
    String nome;
    double duracao;
    int prioridade;
    double relacao;

    public Cirurgia(String nome, double duracao, int prioridade) {
        this.nome = nome;
        this.duracao = duracao;
        this.prioridade = prioridade;
        this.relacao = prioridade / duracao;
    }
}