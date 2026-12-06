import java.util.HashSet;

import java.util.Scanner;

import java.util.Set;

public abstract class Jogador {

    protected String nome;

    protected int moedas;

    protected int idPersonagem;

    protected boolean habilidadeDisponivel;

    protected boolean habilidadeBloqueadaNaRodada = false;

    protected boolean bloqueadoNoTurno;

    protected String tipoJogada;

    protected String palpite;

    protected static Set<Integer> personagensEscolhidos = new HashSet<>();

    public Jogador(String nome) {

        this.nome = nome;

        this.moedas = 0;

        this.habilidadeDisponivel = true;

        this.bloqueadoNoTurno = false;

    }

    public int getMoedas() {

        return moedas;

    }

    public boolean setPersonagem(int idPersonagem) {

        try {

            if (idPersonagem < 1 || idPersonagem > 3) {

                throw new IllegalArgumentException(

                        "Escolha invalida!\n" +

                                "__________________________________________________________________________________________\n" +

                                "1 - Detetive (Vantagem: revelar automaticamente uma letra oculta a cada partida).\n" +

                                "2 - Apostadora (Vantagem: pode cancelar o resultado da roleta e girá-la novamente a cada partida).\n" +

                                "3 - Sabotador (Vantagem: consegue bloquear a habilidade especial do adversário durante a rodada, uma vez por partida).\n" +

                                "__________________________________________________________________________________________");

            }

            if (personagensEscolhidos.contains(idPersonagem)) {

                throw new IllegalArgumentException("Esse personagem ja foi escolhido por outro jogador!");

            }

            this.idPersonagem = idPersonagem;

            personagensEscolhidos.add(idPersonagem);

            return true;

        } catch (IllegalArgumentException e) {

            System.out.println("*Opção inválida! " + e.getMessage());

            return false;

        }

    }

    public void pensarEstrategia() {

        if (bloqueadoNoTurno) {

            System.out.println(nome + " esta bloqueado neste turno!");

            tipoJogada = null;

            palpite = null;

            return;

        }

        Scanner scanner = new Scanner(System.in);

        while (true) {

            try {

                System.out.println("\nVez de " + nome + " - Escolha sua estrategia:");

                System.out.println("1 - Chutar uma letra");

                System.out.println("2 - Adivinhar a palavra completa");

                System.out.print("Digite sua opcao: ");

                int opcao = Integer.parseInt(scanner.nextLine().trim());

                if (opcao == 1) {

                    System.out.print("Digite uma letra: ");

                    String entradaLetra = scanner.nextLine().trim().toUpperCase();

                    if (entradaLetra.length() != 1 || !Character.isLetter(entradaLetra.charAt(0))) {

                        throw new IllegalArgumentException("Digite apenas uma letra valida!");

                    }

                    this.tipoJogada = "LETRA";

                    this.palpite = entradaLetra;

                    return;

                } else if (opcao == 2) {

                    System.out.print("Digite a palavra completa: ");

                    String entradaPalavra = scanner.nextLine().trim().toUpperCase();

                    if (entradaPalavra.isEmpty()) {

                        throw new IllegalArgumentException("A palavra nao pode estar vazia!");

                    }

                    this.tipoJogada = "PALAVRA";

                    this.palpite = entradaPalavra;

                    return;

                } else {

                    throw new IllegalArgumentException("Opcao invalida! Escolha 1 ou 2.");

                }

            } catch (NumberFormatException e) {

                System.out.println("Entrada invalida! Digite apenas o numero 1 ou 2.");

            } catch (IllegalArgumentException e) {

                System.out.println("*Erro: " + e.getMessage());

            }

        }

    }

    public void resetarHabilidadeRodada() {

        this.habilidadeDisponivel = true;

        this.habilidadeBloqueadaNaRodada = false;

    }

    public abstract void aplicarEstrategia();

    public abstract void modificaRegra();

    public abstract String contarHistoria();

}