package model;

public class ResultadoJogada {

    private String nomeJogador;
    private int tentativas;

    public ResultadoJogada(String nomeJogador, int tentativas) {
        this.nomeJogador = nomeJogador;
        this.tentativas = tentativas;
    }

    public String getNomeJogador() {
        return nomeJogador;
    }

    public int getTentativas() {
        return tentativas;
    }
}
