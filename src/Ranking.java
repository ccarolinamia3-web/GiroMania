import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ranking {

    private String nomeArquivo = "ranking.txt";

    public void salvarPontuacao(List<Jogador> jogadores) {
        try {
            FileWriter escritor = new FileWriter(nomeArquivo, true);

            for (Jogador jogador : jogadores){

                escritor.write(jogador.nome + ";" + jogador.getMoedas() + "\n");

            }

            escritor.close();

            System.out.println("Pontuacao gravada no ranking com sucesso!");

        }

        catch (IOException e){

            System.out.println("Erro ao gravar no arquivo de ranking: " + e.getMessage());

        }

    }

    public void exibirRanking(){

        File arquivo = new File(nomeArquivo);

        if (!arquivo.exists()) {

            System.out.println("\nNenhum ranking registrado ainda.");

            return;

        }

        List<String> nomes = new ArrayList<>();

        List<Integer> pontos = new ArrayList<>();

        try {

            Scanner leitor = new Scanner(arquivo);

            while (leitor.hasNextLine()) {

                String linha = leitor.nextLine();

                String[] partes = linha.split(";");

                if (partes.length == 2) {

                    nomes.add(partes[0]);

                    pontos.add(Integer.parseInt(partes[1]));

                }

            }

            leitor.close();

        } catch (Exception e) {

            System.out.println("Erro ao ler o ranking: " + e.getMessage());

            return;
        }

        for (int i = 0; i < pontos.size() - 1; i++) {

            for (int j = i + 1; j < pontos.size(); j++) {

                if (pontos.get(j) > pontos.get(i)) {

                    int tempPonto = pontos.get(i);

                    pontos.set(i, pontos.get(j));

                    pontos.set(j, tempPonto);

                    String tempNome = nomes.get(i);

                    nomes.set(i, nomes.get(j));

                    nomes.set(j, tempNome);

                }

            }

        }

        System.out.println("\n=== RANKING DOS MELHORES JOGADORES ===");

        for (int i = 0; i < nomes.size(); i++) {

            System.out.println((i + 1) + "º Lugar: " + nomes.get(i) + " - " + pontos.get(i) + " moedas");

        }

        System.out.println("======================================");

    }
}