package service;

import model.ResultadoJogada;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RankingService {

    private List<ResultadoJogada> ranking;
    private static final int TOP = 5;

    public RankingService() {
        this.ranking = new ArrayList<>();
    }

    public void adicionarResultado(ResultadoJogada resultado) {
        ranking.add(resultado);
        ranking.sort(Comparator.comparingInt(ResultadoJogada::getTentativas));
        if (ranking.size() > TOP) {
            ranking = ranking.subList(0, TOP);
        }
    }

    public List<ResultadoJogada> getRanking() {
        return ranking;
    }
}
