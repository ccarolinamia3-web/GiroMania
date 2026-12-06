import java.util.*;

public class GiroMania implements Jogo {

    private int totalRodadas;

    private int rodadaAtual;

    private int modoJogo;

    private String nomeModo;

    private String palavraSecreta;

    private char letraPremiada;

    private boolean eventoSurpresaAtivo;

    private boolean rodadaEncerrada;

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

        this.modoJogo = 1;

        this.nomeModo = "Modo Rapido";

        this.totalRodadas = 3;

        this.rodadaAtual = 1;

        this.eventoSurpresaAtivo = false;

        this.rodadaEncerrada = false;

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

    public void configurarModoJogo(int modo, int rodadasPersonalizadas) {

        if (modo == 2) {

            this.modoJogo = 2;

            this.nomeModo = "Modo Classico";

            this.totalRodadas = 5;

        } else if (modo == 3) {

            this.modoJogo = 3;

            this.nomeModo = "Modo Maratona";

            this.totalRodadas = 10;

        } else if (modo == 4) {

            this.modoJogo = 4;

            this.nomeModo = "Modo Personalizado";

            this.totalRodadas = rodadasPersonalizadas;

        } else {

            this.modoJogo = 1;

            this.nomeModo = "Modo Rapido";

            this.totalRodadas = 3;

        }

        System.out.println("Modo selecionado: " + this.nomeModo + " (" + this.totalRodadas + " rodadas/palavras).");

    }

    @Override

    public ArrayList<Jogador> iniciarJogo() {

        Scanner scanner = new Scanner(System.in);

        Jogador.personagensEscolhidos.clear();

        boolean modoValido = false;

        while (!modoValido) {

            try {

                System.out.println("\nEscolha o modo de jogo:");

                System.out.println("1 - Modo Rapido (3 rodadas)");

                System.out.println("2 - Modo Classico (5 rodadas)");

                System.out.println("3 - Modo Maratona (10 rodadas)");

                System.out.println("4 - Modo Personalizado (quantidade definida pelos jogadores)");

                System.out.print("Digite sua opcao: ");

                int escolhaModo = Integer.parseInt(scanner.nextLine().trim());

                int rodadasPersonalizadas = 3;

                if (escolhaModo == 4) {

                    boolean qtdValida = false;

                    while (!qtdValida) {

                        try {

                            System.out.print("Quantas rodadas/palavras voce quer jogar? ");

                            rodadasPersonalizadas = Integer.parseInt(scanner.nextLine().trim());

                            if (rodadasPersonalizadas >= 1) {

                                qtdValida = true;

                            } else {

                                System.out.println("Digite um numero maior ou igual a 1.");

                            }

                        } catch (NumberFormatException e) {

                            System.out.println("Entrada invalida! Digite um numero inteiro.");

                        }

                    }

                    configurarModoJogo(escolhaModo, rodadasPersonalizadas);

                    modoValido = true;

                } else if (escolhaModo >= 1 && escolhaModo <= 3) {

                    configurarModoJogo(escolhaModo, rodadasPersonalizadas);

                    modoValido = true;

                } else {

                    System.out.println("Modo invalido! Escolha 1, 2, 3 ou 4.");

                }

            } catch (NumberFormatException e) {

                System.out.println("Entrada invalida! Digite apenas o numero 1, 2, 3 ou 4.");

            }

        }

        for (int i = 0; i < jogadores.size(); i++) {

            Jogador jogadorAtual = jogadores.get(i);

            boolean personagemValido = false;

            while (!personagemValido) {

                try {

                    System.out.println("\nEscolha o personagem para " + jogadorAtual.nome + ":");

                    System.out.println("__________________________________________________________________________________________\n" +

                            "1 - Detetive (Vantagem: revelar automaticamente uma letra oculta a cada palavra).\n" +

                            "2 - Apostadora (Vantagem: pode cancelar o resultado da roleta e girá-la novamente a cada palavra).\n" +

                            "3 - Sabotador (Vantagem: consegue bloquear a habilidade especial do adversário a cada palavra).\n" +

                            "__________________________________________________________________________________________\n");

                    int escolha = Integer.parseInt(scanner.nextLine().trim());

                    personagemValido = jogadorAtual.setPersonagem(escolha);

                    if (personagemValido) {

                        Jogador novoPersonagem;

                        if (escolha == 1) {

                            novoPersonagem = new Detetive(jogadorAtual.nome);

                        } else if (escolha == 2) {

                            novoPersonagem = new Apostadora(jogadorAtual.nome);

                        } else {

                            novoPersonagem = new Sabotador(jogadorAtual.nome);

                        }

                        novoPersonagem.idPersonagem = escolha;

                        jogadores.set(i, novoPersonagem);

                        System.out.println(novoPersonagem.contarHistoria());

                    }

                } catch (Exception e) {

                    System.out.println("Escolha invalida! Escolha entre as opcoes 1, 2 ou 3.");

                }

            }

        }

        return jogadores;

    }

    public void iniciarRodada() {

        this.rodadaEncerrada = false;

        for (Jogador jogador : jogadores) {

            jogador.resetarHabilidadeRodada();

        }

        sortearPalavraSecreta();

        sortearLetraPremiada();

        verificarEventoSurpresa();

    }

    public void encerrarRodada() {

        restaurarPontuacaoTemporaria();

        this.eventoSurpresaAtivo = false;

        this.rodadaAtual++;

    }

    public String formatarPainelPalavra() {

        if (palavraSecreta == null || palavraSecreta.isEmpty()) {

            return "";

        }

        StringBuilder painel = new StringBuilder();

        for (int i = 0; i < palavraSecreta.length(); i++) {

            char atual = Character.toUpperCase(palavraSecreta.charAt(i));

            if (!Character.isLetter(atual)) {

                painel.append(atual);

            } else if (letrasReveladas.contains(atual)) {

                painel.append(atual);

            } else {

                painel.append('_');

            }

            if (i < palavraSecreta.length() - 1) {

                painel.append(' ');

            }

        }

        return painel.toString();

    }

    public boolean palavraCompletaDescoberta() {

        if (palavraSecreta == null || palavraSecreta.isEmpty()) {

            return false;

        }

        for (int i = 0; i < palavraSecreta.length(); i++) {

            char atual = Character.toUpperCase(palavraSecreta.charAt(i));

            if (Character.isLetter(atual) && !letrasReveladas.contains(atual)) {

                return false;

            }

        }

        return true;

    }

    public void revelarLetraOcultaAutomatica() {

        if (palavraSecreta == null || palavraSecreta.isEmpty()) {

            return;

        }

        List<Character> ocultas = new ArrayList<>();

        for (int i = 0; i < palavraSecreta.length(); i++) {

            char atual = Character.toUpperCase(palavraSecreta.charAt(i));

            if (Character.isLetter(atual) && !letrasReveladas.contains(atual) && !ocultas.contains(atual)) {

                ocultas.add(atual);

            }

        }

        if (!ocultas.isEmpty()) {

            char escolhida = ocultas.get(random.nextInt(ocultas.size()));

            letrasReveladas.add(escolhida);

            letrasTentadas.add(escolhida);

            System.out.println("Detetive revelou a letra oculta: " + escolhida);

            if (palavraCompletaDescoberta()) {

                this.rodadaEncerrada = true;

            }

        }

    }

    private int processarLetraEscolhida(Jogador jogador, char letra, int valorBaseRoleta) {

        char letraMaiuscula = Character.toUpperCase(letra);

        if (letrasTentadas.contains(letraMaiuscula)) {

            System.out.println("A letra '" + letraMaiuscula + "' ja foi tentada! Voce perde a vez.");

            return 0;

        }

        letrasTentadas.add(letraMaiuscula);

        int ocorrencias = 0;

        for (int i = 0; i < palavraSecreta.length(); i++) {

            char atual = Character.toUpperCase(palavraSecreta.charAt(i));

            if (atual == letraMaiuscula) {

                ocorrencias++;

            }

        }

        if (ocorrencias == 0) {

            System.out.println("A letra '" + letraMaiuscula + "' nao existe na palavra secreta! A vez passa.");

            return 0;

        }

        letrasReveladas.add(letraMaiuscula);

        int ganho = valorBaseRoleta * ocorrencias;

        if (letraMaiuscula == Character.toUpperCase(this.letraPremiada)) {

            ganho += 300;

            System.out.println("Voce acertou a LETRA PREMIADA '" + letraMaiuscula + "' e ganhou +300 moedas extras!");

        }

        jogador.moedas += ganho;

        System.out.println("A letra '" + letraMaiuscula + "' aparece " + ocorrencias + " vez(es)! Ganho: +" + ganho + " moedas.");

        if (palavraCompletaDescoberta()) {

            jogador.moedas += 1000;

            this.rodadaEncerrada = true;

            System.out.println("Palavra descoberta por " + jogador.nome + "! Bonus de +1000 moedas e fim da rodada!");

        }

        return ocorrencias;

    }

    @Override

    public void jogarTurno(Jogador jogador) {

        if (jogador == null || rodadaEncerrada) {

            return;

        }

        if (jogador.bloqueadoNoTurno) {

            System.out.println(jogador.nome + " esta bloqueado neste turno!");

            jogador.bloqueadoNoTurno = false;

            return;

        }

        Scanner scanner = new Scanner(System.in);

        boolean continuarNoTurno = true;

        while (continuarNoTurno && !rodadaEncerrada) {

            System.out.println("\nRodada " + rodadaAtual + "/" + totalRodadas + " [" + nomeModo + "] - Vez de " + jogador.nome);

            System.out.println("Palavra: " + formatarPainelPalavra());

            pontuacao();

            if (jogador instanceof Detetive && jogador.habilidadeDisponivel && !jogador.habilidadeBloqueadaNaRodada) {

                System.out.println("[Detetive] " + jogador.nome + ", deseja usar a habilidade para revelar uma letra oculta antes do palpite? (s/n)");

                if ("s".equalsIgnoreCase(scanner.nextLine().trim())) {

                    jogador.modificaRegra();

                    revelarLetraOcultaAutomatica();

                    if (rodadaEncerrada) {

                        break;

                    }

                }

            } else if (jogador instanceof Sabotador && jogador.habilidadeDisponivel && !jogador.habilidadeBloqueadaNaRodada) {

                System.out.println("[Sabotador] " + jogador.nome + ", deseja usar a habilidade para bloquear a habilidade do adversario nesta rodada? (s/n)");

                if ("s".equalsIgnoreCase(scanner.nextLine().trim())) {

                    jogador.modificaRegra();

                    for (Jogador outro : jogadores) {

                        if (outro != jogador) {

                            outro.habilidadeBloqueadaNaRodada = true;

                        }

                    }

                }

            }

            String resultadoRoleta = girarRoleta();

            System.out.println("Resultado da roleta para " + jogador.nome + ": " + resultadoRoleta);

            if (jogador instanceof Apostadora && jogador.habilidadeDisponivel && !jogador.habilidadeBloqueadaNaRodada) {

                System.out.println("[Apostadora] " + jogador.nome + ", deseja cancelar o resultado '" + resultadoRoleta + "' e girar a roleta novamente? (s/n)");

                if ("s".equalsIgnoreCase(scanner.nextLine().trim())) {

                    jogador.modificaRegra();

                    resultadoRoleta = girarRoleta();

                    System.out.println("Novo resultado da roleta para " + jogador.nome + ": " + resultadoRoleta);

                }

            }

            if ("Giro Bônus".equalsIgnoreCase(resultadoRoleta)) {

                System.out.println("Giro Bonus! " + jogador.nome + " gira a roleta novamente.");

                continue;

            }

            if ("Passa a Vez".equalsIgnoreCase(resultadoRoleta)) {

                System.out.println("Passa a vez! O turno de " + jogador.nome + " terminou.");

                break;

            }

            if ("Perde Metade".equalsIgnoreCase(resultadoRoleta)) {

                jogador.moedas = jogador.getMoedas() / 2;

                System.out.println(jogador.nome + " perdeu metade das moedas! Saldo atual: " + jogador.getMoedas());

                break;

            }

            if ("Perde Tudo".equalsIgnoreCase(resultadoRoleta)) {

                jogador.moedas = 0;

                System.out.println(jogador.nome + " perdeu todas as moedas e encerrou o turno!");

                break;

            }

            int valorBase = 0;

            if ("Dobro de Moedas".equalsIgnoreCase(resultadoRoleta)) {

                jogador.moedas = jogador.getMoedas() * 2;

                valorBase = 200;

                System.out.println("Dobro de Moedas aplicado! Saldo atual: " + jogador.getMoedas());

            } else if ("Letra Premiada".equalsIgnoreCase(resultadoRoleta)) {

                valorBase = 300;

            } else {

                try {

                    valorBase = Integer.parseInt(resultadoRoleta.trim());

                } catch (Exception e) {

                    valorBase = 0;

                }

            }

            jogador.pensarEstrategia();

            jogador.aplicarEstrategia();

            if ("PALAVRA".equalsIgnoreCase(jogador.tipoJogada)) {

                boolean acertou = verificarDesafioPalavra(jogador, jogador.palpite);

                if (acertou) {

                    this.rodadaEncerrada = true;

                }

                continuarNoTurno = false;

            } else if ("LETRA".equalsIgnoreCase(jogador.tipoJogada) && jogador.palpite != null && !jogador.palpite.isEmpty()) {

                char letra = jogador.palpite.trim().toUpperCase().charAt(0);

                int acertos = processarLetraEscolhida(jogador, letra, valorBase);

                if (acertos <= 0 || rodadaEncerrada) {

                    continuarNoTurno = false;

                }

            } else {

                continuarNoTurno = false;

            }

        }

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

    public ArrayList<Jogador> getJogadores() {

        return jogadores;

    }

    public boolean isRodadaEncerrada() {

        return rodadaEncerrada;

    }

}