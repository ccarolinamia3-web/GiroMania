import java.util.ArrayList;

import java.util.List;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GiroMania jogo = new GiroMania();

        ArrayList<Jogador> jogadores = jogo.getJogadores();

        int numJogadores = 2;   //

        System.out.println("******** BEM-VINDO AO GIROMANIA ******");

        for (int i = 1; i <= numJogadores; i++) {

            System.out.print("Digite o nome do jogador " + i + ": ");

            String nome = scanner.nextLine().trim();

            if (nome.isEmpty()) {

                nome = "Jogador " + i;

            }

            jogadores.add(new Detetive(nome));

        }

        jogadores = jogo.iniciarJogo();

        int indiceTurno = 0;

        while (!jogo.jogoAcabou()) {

            jogo.iniciarRodada();

            while (!jogo.isRodadaEncerrada() && !jogadores.isEmpty()) {

                Jogador jogadorAtual = jogadores.get(indiceTurno % jogadores.size());

                jogo.jogarTurno(jogadorAtual);

                indiceTurno++;

            }

            jogo.encerrarRodada();

        }

        jogo.pontuacao();

        exibirResultadoFinal(jogadores);

        Ranking ranking = new Ranking();

        ranking.salvarPontuacao(jogadores);

        ranking.exibirRanking();

    }

    private static void exibirResultadoFinal(List<Jogador> jogadores) {

        if (jogadores == null || jogadores.isEmpty()) {

            return;

        }

        int maiorPontuacao = jogadores.get(0).getMoedas();

        for (Jogador jogador : jogadores) {

            if (jogador.getMoedas() > maiorPontuacao) {

                maiorPontuacao = jogador.getMoedas();

            }

        }

        List<Jogador> vencedores = new ArrayList<>();

        for (Jogador jogador : jogadores) {

            if (jogador.getMoedas() == maiorPontuacao) {

                vencedores.add(jogador);

            }

        }

        System.out.println("\n***** FIM DE JOGO *****");

        if (vencedores.size() > 1) {

            System.out.print("Empate com " + maiorPontuacao + " moedas entre: ");

            for (int i = 0; i < vencedores.size(); i++) {

                System.out.print(vencedores.get(i).nome);

                if (i < vencedores.size() - 1) {

                    System.out.print(", ");

                }

            }

            System.out.println("!");

        } else {

            System.out.println("Vencedor(a): " + vencedores.get(0).nome + " com " + maiorPontuacao + " moedas!");

        }

    }

}