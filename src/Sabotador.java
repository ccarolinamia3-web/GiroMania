public final class Sabotador extends Jogador {

    private boolean habilidadeBloqueio;

    public Sabotador(String nome){

        super(nome);

        this.idPersonagem = 3;

        this.habilidadeBloqueio = false;
    }

    @Override

    public void resetarHabilidadeRodada(){

        super.resetarHabilidadeRodada();

        this.habilidadeBloqueio = false;

    }

    @Override

    public void modificaRegra(){

        if (habilidadeBloqueadaNaRodada){

            System.out.println("Habilidade do Sabotador bloqueada nesta rodada!");

            return;

        }

        if (habilidadeBloqueio){

            System.out.println("O Sabotador ja usou o bloqueio nesta rodada!");

            return;

        }

        habilidadeBloqueio = true;

        habilidadeDisponivel = false;

        System.out.println("Sabotador bloqueou a habilidade especial do adversario durante esta rodada!");

    }

    @Override

    public void aplicarEstrategia(){

        if (bloqueadoNoTurno || tipoJogada == null || palpite == null) {

            return;

        }

        if ("LETRA".equals(tipoJogada)){

            char letra = palpite.charAt(0);

            System.out.println(nome + " (Sabotador) aplicou o palpite de letra: " + letra);

        }

        else if ("PALAVRA".equals(tipoJogada)){

            System.out.println(nome + " (Sabotador) tentou a palavra: " + palpite);
        }
    }


    @Override

    public String contarHistoria() {

        return "\n========== SABOTADOR ==========\n" +

                "Nome: Sabotador\n" +

                "Idade: 40 anos\n" +

                "=================================\n" +

                "História:\n" +

                "Calculista e astuto, possui altas habilidades em " +

                "atrapalhar o adversário e virar o jogo a seu favor.\n\n" +

                "Regra modificada / Habilidade Especial: Bloqueio de Habilidade\n" +

                "A cada palavra (rodada), na sua vez de jogar, consegue bloquear " +

                "a habilidade especial do adversário durante a rodada.\n" +

                "=================================\n";
    }

}