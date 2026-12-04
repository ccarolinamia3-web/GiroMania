import java.util.*;

public class GiroMania implements Jogo {

    private int totalRodadas;

    private int rodadaAtual;

    private String palavraSecreta;

    private char letraPremiada;

    private boolean eventoSurpresaAtivo;

    private List<String> bancoPalavras;

    private List<String> opcoesRoleta;

    private Set<Character> letrasReveladas;

    private Set<Character> letrasTentadas;

    private Set<String> palavrasUsadas;

    private Map<String, Integer> historicoPontuacao;

    private ArrayList<Jogador> jogadores;

    private Random random;

    private Map<String, Integer> moedasOriginaisAntesDaTroca;

    private boolean trocaPontuacaoAtiva;

    public GiroMania() {

        this.totalRodadas = 3;

        this.rodadaAtual = 1;

        this.eventoSurpresaAtivo = false;

        this.random = new Random();

        this.letrasReveladas = new HashSet<>();

        this.letrasTentadas = new HashSet<>();

        this.palavrasUsadas = new HashSet<>();

        this.historicoPontuacao = new HashMap<>();

        this.jogadores = new ArrayList<>();

        this.opcoesRoleta = new ArrayList<>();

        this.opcoesRoleta.add("100");

        this.opcoesRoleta.add("200");

        this.opcoesRoleta.add("300");

        this.opcoesRoleta.add("500");

        this.opcoesRoleta.add("Dobro de Moedas");

        this.opcoesRoleta.add("Letra Premiada");

        this.opcoesRoleta.add("Perde Metade");

        this.opcoesRoleta.add("Perde Tudo");

        this.opcoesRoleta.add("Passa a Vez");

        this.bancoPalavras = new ArrayList<>(Arrays.asList(

                "ALFANDEGA",

                "AVESTRUZ",

                "ESQUELETO",

                "ESTACIONAMENTO",

                "WEBCAM",

                "APLICATIVO",

                "PRIMAVERA",

                "LIQUIDIFICADOR",

                "AMENDOIM",

                "POUSADA",

                "CICLONE",

                "QUADRINHOS",

                "TERMOMETRO",

                "HERCULES",

                "NADADEIRA",

                "ENFERMARIA",

                "INGLATERRA",

                "JOALHERIA",

                "CHURRASCARIA",

                "PROFESSOR",

                "MARROCOS",

                "PRESIDENTE",

                "GELATINA",

                "TOCANTINS",

                "CAFETERIA",

                "CATEDRAL",

                "METAVERSO",

                "ANIVERSARIO",

                "JABUTICABEIRA",

                "MICROPIGMENTACAO"

        ));

    }

    @Override

    public ArrayList<Jogador> iniciarJogo() {

        Scanner scanner = new Scanner(System.in);

        for (Jogador jogador : jogadores) {

            boolean personagemValido = false;

            while (!personagemValido) {

                try {

                    System.out.println("\nEscolha o personagem para " + jogador.nome + ":");

                    System.out.println("__________________________________________________________________________________________\n" +

                            "1 - Detetive (Vantagem: revelar automaticamente uma letra oculta a cada partida).\n" +

                            "2 - Apostadora (Vantagem: pode cancelar o resultado da roleta e girá-la novamente a cada partida).\n" +

                            "3 - Sabotador (Vantagem: consegue bloquear a habilidade especial do adversário uma vez a cada partida).\n" +

                            "__________________________________________________________________________________________\n");

                    int escolha = Integer.parseInt(scanner.nextLine());

                    personagemValido = jogador.setPersonagem(escolha);

                } catch (Exception e) {

                    System.out.println("Escolha invalida! Escolha ente as opçãoes 1, 2 ou 3.");

                }

            }

        }

        return jogadores;

    }

    @Override

    public void jogarTurno(Jogador jogador) {

        if (jogador == null) {

            return;

        }

        if (jogador.bloqueadoNoTurno) {

            System.out.println(jogador.nome + " esta bloqueado neste turno!");

            jogador.bloqueadoNoTurno = false;

            return;

        }

        System.out.println("\nRodada " + rodadaAtual + "/" + totalRodadas + " - Vez de " + jogador.nome);

        String resultadoRoleta = girarRoleta();

        System.out.println("Resultado da roleta: " + resultadoRoleta);

        jogador.pensarEstrategia();

        jogador.aplicarEstrategia();

        pontuacao();

    }

    @Override

    public boolean jogoAcabou() {

        return rodadaAtual > totalRodadas;

    }

    public void pontuacao() {

        if (jogadores == null || jogadores.isEmpty()) {

            return;

        }

        System.out.println("\n--- PONTUACAO ATUAL ---");

        for (Jogador jogador : jogadores) {

            System.out.println(jogador.nome + ": " + jogador.getMoedas() + " moedas");

            if (historicoPontuacao != null) {

                historicoPontuacao.put(jogador.nome, jogador.getMoedas());

            }

        }

    }

    public void sortearPalavraSecreta() {

        if (bancoPalavras == null || bancoPalavras.isEmpty()) {

            return;

        }

        if (palavrasUsadas.size() == bancoPalavras.size()) {

            palavrasUsadas.clear();

        }

        String sorteada;

        do {

            int indice = random.nextInt(bancoPalavras.size());

            sorteada = bancoPalavras.get(indice);

        } while (palavrasUsadas.contains(sorteada));

        palavrasUsadas.add(sorteada);

        this.palavraSecreta = sorteada;

        this.letrasReveladas.clear();

        this.letrasTentadas.clear();

    }

    public String girarRoleta() {

        if (opcoesRoleta == null || opcoesRoleta.isEmpty()) {

            return null;

        }

        int indice = random.nextInt(opcoesRoleta.size());

        return opcoesRoleta.get(indice);

    }

    public void sortearLetraPremiada() {

        List<Character> candidatas = new ArrayList<>();

        if (palavraSecreta != null && !palavraSecreta.isEmpty()) {

            for (int i = 0; i < palavraSecreta.length(); i++) {

                char atual = Character.toUpperCase(palavraSecreta.charAt(i));

                if (Character.isLetter(atual) && !candidatas.contains(atual)) {

                    candidatas.add(atual);

                }

            }

        }

        if (!candidatas.isEmpty()) {

            int indice = random.nextInt(candidatas.size());

            this.letraPremiada = candidatas.get(indice);

        } else {

            int deslocamento = random.nextInt(26);

            this.letraPremiada = (char) ('A' + deslocamento);

        }

        System.out.println("Essa rodada tem uma letra premiada!!");

    }

    public void verificarEventoSurpresa() {

        if (rodadaAtual <= 0 || rodadaAtual % 3 != 0) {

            this.eventoSurpresaAtivo = false;

            return;

        }

        this.eventoSurpresaAtivo = true;

        int tipoEvento = random.nextInt(2);

        if (tipoEvento == 0) {

            System.out.println("\nEVENTO SURPRESA: DICA!");

            exibirDicaPalavra();

        } else {

            System.out.println("\nEVENTO SURPRESA: TROCA TEMPORARIA DE PONTUACAO!");

            aplicarTrocaTemporariaPontuacao();

        }

    }

    public void exibirDicaPalavra() {

        if (palavraSecreta == null || palavraSecreta.isEmpty()) {

            System.out.println("Nenhuma palavra secreta sorteada para gerar dica.");

            return;

        }

        char primeiraLetra = palavraSecreta.charAt(0);

        char ultimaLetra = palavraSecreta.charAt(palavraSecreta.length() - 1);

        System.out.println("DICA: A palavra tem " + palavraSecreta.length() + " letras, comeca com '" + primeiraLetra + "' e termina com '" + ultimaLetra + "'.");

    }

    public void aplicarTrocaTemporariaPontuacao() {

        if (jogadores == null || jogadores.size() < 2) {

            return;

        }

        this.moedasOriginaisAntesDaTroca = new HashMap<>();

        for (Jogador jogador : jogadores) {

            this.moedasOriginaisAntesDaTroca.put(jogador.nome, jogador.getMoedas());

        }

        List<Integer> saldos = new ArrayList<>();

        for (Jogador jogador : jogadores) {

            saldos.add(jogador.getMoedas());

        }

        for (int i = 0; i < jogadores.size(); i++) {

            int proximoSaldo = saldos.get((i + 1) % saldos.size());

            jogadores.get(i).moedas = proximoSaldo;

        }

        this.trocaPontuacaoAtiva = true;

        System.out.println("As pontuacoes dos jogadores foram trocadas temporariamente!");

    }

    public void restaurarPontuacaoTemporaria() {

        if (!trocaPontuacaoAtiva || moedasOriginaisAntesDaTroca == null || jogadores == null) {

            return;

        }

        for (Jogador jogador : jogadores) {

            if (moedasOriginaisAntesDaTroca.containsKey(jogador.nome)) {

                jogador.moedas = moedasOriginaisAntesDaTroca.get(jogador.nome);

            }

        }

        this.trocaPontuacaoAtiva = false;

        this.moedasOriginaisAntesDaTroca.clear();

        System.out.println("As pontuacoes originais foram restauradas!");

    }

    public boolean verificarDesafioPalavra(Jogador jogador, String tentativaPalavra) {

        if (jogador == null || palavraSecreta == null || tentativaPalavra == null) {

            return false;

        }

        String limpaTentativa = tentativaPalavra.trim().toUpperCase();

        String secretaLimpa = palavraSecreta.trim().toUpperCase();

        if (limpaTentativa.equals(secretaLimpa)) {

            jogador.moedas += 1000;

            System.out.println("Parabens, " + jogador.nome + "! Voce acertou a palavra secreta e ganhou +1000 moedas!");

            return true;

        } else {

            jogador.bloqueadoNoTurno = true;

            System.out.println("Que pena, " + jogador.nome + "! Voce errou a palavra e perdeu a vez.");

            return false;

        }

    }

    }

