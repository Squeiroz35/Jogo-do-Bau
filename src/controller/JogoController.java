package controller;

import model.BauProxy;
import model.Jogador;
import model.ResultadoJogada;
import service.RankingService;
import view.JogoView;

public class JogoController {

    private JogoView view;
    private RankingService rankingService;
    private Jogador jogador;

    public JogoController() {
        this.view = new JogoView();
        this.rankingService = new RankingService();
    }

    public void iniciar() {
        view.exibirBoasVindas();
        String nome = view.pedirNome();
        this.jogador = new Jogador(nome);

        boolean continuarJogando = true;

        while (continuarJogando) {
            jogar();
            view.exibirRanking(rankingService.getRanking());

            Boolean jogarNovamente = null;
            while (jogarNovamente == null) {
                jogarNovamente = view.perguntarJogarNovamente();
                if (jogarNovamente == null) {
                    view.exibirMensagem("⚠️  Opção inválida! Digite apenas 's' para sim ou 'n' para não.");
                }
            }

            if (jogarNovamente) {
                Boolean trocarJogador = null;
                while (trocarJogador == null) {
                    trocarJogador = view.perguntarTrocarJogador();
                    if (trocarJogador == null) {
                        view.exibirMensagem("⚠️  Opção inválida! Digite apenas 's' para sim ou 'n' para não.");
                    }
                }
                if (trocarJogador) {
                    String novoNome = view.pedirNome();
                    this.jogador = new Jogador(novoNome);
                }
            } else {
                continuarJogando = false;
            }
        }

        view.exibirMensagem("\n🗝️  Obrigado por jogar! Até a próxima aventura! 🗝️\n");
    }

    private void jogar() {
        BauProxy bau = new BauProxy();
        boolean acertou = false;

        view.exibirMensagem("\n🗝️  " + jogador.getNome() + ", os 100 baús estão à sua frente...");
        view.exibirMensagem("    Qual deles a sua chave mágica abre?\n");

        while (!acertou) {
            int palpite = view.pedirPalpite();
            view.exibirBauFechado(palpite);

            acertou = bau.tentarAbrir(palpite);

            if (!acertou) {
                int bauSecreto = bau.getNumeroBauSecreto();
                if (palpite < bauSecreto) {
                    view.exibirMaior();
                } else {
                    view.exibirMenor();
                }
            }
        }

        int tentativas = bau.getTentativas();
        view.exibirVitoria(tentativas, jogador.getNome());

        ResultadoJogada resultado = new ResultadoJogada(jogador.getNome(), tentativas);
        rankingService.adicionarResultado(resultado);
    }
}