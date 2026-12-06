public final class Detetive extends Jogador {

    private boolean habilidadeRevelacao;

    public Detetive(String nome) {
        super(nome);
        this.idPersonagem = 1;
        this.habilidadeRevelacao = false;
    }

    @Override
    public void resetarHabilidadeRodada() {
        super.resetarHabilidadeRodada();
        this.habilidadeRevelacao = false;
    }

    @Override
    public void modificaRegra() {
        if (habilidadeBloqueadaNaRodada) {
            System.out.println("Habilidade do Detetive bloqueada nesta rodada!");
            return;
        }
        if (habilidadeRevelacao) {
            System.out.println("O Detetive ja usou a revelacao automatica nesta rodada!");
            return;
        }
        habilidadeRevelacao = true;
        habilidadeDisponivel = false;
        System.out.println("Detetive ativou a revelacao automatica de uma letra oculta!");
    }

    @Override
    public void aplicarEstrategia() {
        if (bloqueadoNoTurno || tipoJogada == null || palpite == null) {
            return;
        }
        if ("LETRA".equals(tipoJogada)) {
            char letra = palpite.charAt(0);
            System.out.println(nome + " (Detetive) aplicou o palpite de letra: " + letra);
        } else if ("PALAVRA".equals(tipoJogada)) {
            System.out.println(nome + " (Detetive) tentou a palavra: " + palpite);
        }
    }

    @Override
    public String contarHistoria() {
        return "\n========== DETETIVE ==========\n" +
                "Idade: 30 anos\n" +
                "História:\n" +
                "Investigador nato e apaixonado por mistérios, ele " +
                "repara em cada detalhe e sabe exatamente onde " +
                "procurar quando surge uma pista.\n\n" +
                "Regra modificada / Habilidade Especial: Revelação de Letra\n" +
                "A cada palavra (rodada), pode revelar automaticamente uma letra oculta " +
                "antes de escolher uma letra na sua vez padrão.\n" +
                "==============================\n";
    }
}