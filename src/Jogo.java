import java.util.ArrayList;

public interface Jogo {

    ArrayList<Jogador> iniciarJogo();

    void jogarTurno(Jogador jogador);

    boolean jogoAcabou();

    static int criarNumeroAleatorio() {

        return 0;

    }

}
