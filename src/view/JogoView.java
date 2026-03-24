package view;
 
import model.ResultadoJogada;
 
import java.util.List;
import java.util.Scanner;
 
public class JogoView {
 
    private Scanner scanner;
 
    public JogoView() {
        this.scanner = new Scanner(System.in);
    }
 
    public void exibirBoasVindas() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   🗝️  BEM-VINDO AO JOGO DA CHAVE!  🗝️    ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  Você possui uma chave mágica que abre");
        System.out.println("  apenas UM dos 100 baús numerados (1-100).");
        System.out.println("  Descubra qual baú ela abre!");
        System.out.println();
    }
 
    public String pedirNome() {
        System.out.print("👤 Digite seu nome: ");
        return scanner.nextLine().trim();
    }
 
    public int pedirPalpite() {
        while (true) {
            System.out.print("\n🗝️  Tente abrir o baú número: ");
            try {
                int numero = Integer.parseInt(scanner.nextLine().trim());
                if (numero >= 1 && numero <= 100) {
                    return numero;
                } else {
                    System.out.println("⚠️  Digite um número entre 1 e 100!");
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Entrada inválida! Digite um número.");
            }
        }
    }
 
    public void exibirMaior() {
        System.out.println("🔼 A chave não abre... O baú certo tem número MAIOR!");
    }
 
    public void exibirMenor() {
        System.out.println("🔽 A chave não abre... O baú certo tem número MENOR!");
    }
 
    public void exibirVitoria(int tentativas, String nomeJogador) {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║         🔓 O BAÚ FOI ABERTO! 🔓          ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();
        exibirAnimacaoBau();
        System.out.println();
        System.out.println("  🎉 Parabéns, " + nomeJogador + "!");
        System.out.println("  ✨ Você encontrou o baú certo em " + tentativas + " tentativa(s)!");
        System.out.println();
    }
 
    private void exibirAnimacaoBau() {
        System.out.println("       _________");
        System.out.println("      /         \\");
        System.out.println("     | 💎 💰 💍 |  ← baú aberto!");
        System.out.println("     |___________|");
        System.out.println("     |___________|");
    }
 
    public void exibirBauFechado(int numeroBau) {
        System.out.println();
        System.out.println("       _________");
        System.out.println("      |_________|  🔒 Baú #" + numeroBau);
        System.out.println("      |    🔒   |");
        System.out.println("      |_________|");
        System.out.println();
    }
 
    public void exibirRanking(List<ResultadoJogada> ranking) {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║             🏆 TOP 5 RANKING 🏆           ║");
        System.out.println("╚══════════════════════════════════════════╝");
        if (ranking.isEmpty()) {
            System.out.println("  (nenhum resultado ainda)");
        } else {
            String[] medalhas = {"🥇", "🥈", "🥉", "4️⃣ ", "5️⃣ "};
            for (int i = 0; i < ranking.size(); i++) {
                ResultadoJogada r = ranking.get(i);
                System.out.printf("  %s %-20s → %d tentativa(s)%n",
                        medalhas[i], r.getNomeJogador(), r.getTentativas());
            }
        }
        System.out.println();
    }
 
    // AJUSTE: retorno Boolean (objeto) para permitir null em caso de entrada inválida
    public Boolean perguntarJogarNovamente() {
        System.out.print("🔁 Jogar novamente? (s/n): ");
        String resposta = scanner.nextLine().trim().toLowerCase();
        if (resposta.equals("s") || resposta.equals("sim")) return true;
        if (resposta.equals("n") || resposta.equals("não") || resposta.equals("nao")) return false;
        return null;
    }
 
    // AJUSTE: retorno Boolean (objeto) para permitir null em caso de entrada inválida
    public Boolean perguntarTrocarJogador() {
        System.out.print("🔄 Trocar jogador? (s/n): ");
        String resposta = scanner.nextLine().trim().toLowerCase();
        if (resposta.equals("s") || resposta.equals("sim")) return true;
        if (resposta.equals("n") || resposta.equals("não") || resposta.equals("nao")) return false;
        return null;
    }
 
    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }
}