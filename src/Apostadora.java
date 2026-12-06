public final class Apostadora extends Jogador {

    private boolean habilidadeRegiro;

    public Apostadora(String nome){

        super(nome);

        this.idPersonagem = 2;

        this.habilidadeRegiro = false;

    }

    @Override

    public void resetarHabilidadeRodada(){


        super.resetarHabilidadeRodada();

        this.habilidadeRegiro = false;
    }


    @Override

    public void modificaRegra(){

        if (habilidadeBloqueadaNaRodada){

            System.out.println("Habilidade da Apostadora bloqueada nesta rodada!");

            return;
        }

        if (habilidadeRegiro){

            System.out.println("A Apostadora ja usou o novo giro nesta rodada!");

            return;

        }

        habilidadeRegiro = true;

        habilidadeDisponivel = false;

        System.out.println("Apostadora cancelou o resultado da roleta e vai girar novamente!");

    }

    @Override

    public void aplicarEstrategia(){

        if (bloqueadoNoTurno || tipoJogada == null || palpite == null) {

            return;

        }

        if ("LETRA".equals(tipoJogada)){

            char letra = palpite.charAt(0);


            System.out.println(nome + " (Apostadora) aplicou o palpite de letra: " + letra);

        }

        else if ("PALAVRA".equals(tipoJogada)){


            System.out.println(nome + " (Apostadora) tentou a palavra: " + palpite);

        }

    }

    @Override

    public String contarHistoria(){

        return "\n========== APOSTADORA ==========\n" +

                "Nome: Apostadora\n" +

                "Idade: 20 anos\n" +

                "================================\n" +

                "História:\n" +

                "Confiante e destemida, não tem medo de arriscar " +

                "e está sempre disposta a desafiar a própria sorte.\n\n" +

                "Regra modificada / Habilidade Especial: Novo Giro\n" +

                "A cada palavra (rodada), após visualizar o resultado da roleta, " +

                "pode cancelar o resultado obtido e girá-la novamente, tendo " +

                "uma segunda oportunidade de alcançar um resultado diferente.\n" +

                "================================\n";

    }

}