import java.util.Scanner;

public class ProblemaDasIhas {

    public ProblemaDasIhas() {

        int[][] mapa = montaMapa();
        System.out.println();
        exibeMapa(mapa);
        System.out.println();

        int numeroIlhas = 0;

        for(int i = 0; i < mapa.length; i++) {
            for(int j = 0; j < mapa[i].length; j++) {
                if(mapa[i][j] == 1) {
                    numeroIlhas++;
                    zerarVizinhos(mapa, i, j);
                }
            }
        }
        System.out.println("Número de ilhas encontradas: " + numeroIlhas);
    }

    private void zerarVizinhos(int[][] mapa, int i, int j) {

        if(i < 0 ||i >= mapa.length || j < 0 ||  j >= mapa[i].length ||   mapa[i][j] == 0) {
            return;
        }

        mapa[i][j] = 0;
        zerarVizinhos(mapa, i, j + 1); // direita
        zerarVizinhos(mapa, i, j - 1); // esquerda
        zerarVizinhos(mapa, i - 1, j); // cima
        zerarVizinhos(mapa, i + 1, j); // baixo
        zerarVizinhos(mapa, i + 1, j + 1); // diagonal inferior direita
        zerarVizinhos(mapa, i + 1, j - 1); // diagonal inferior esquerda
        zerarVizinhos(mapa, i - 1, j - 1); // diagonal superior esquerda
        zerarVizinhos(mapa, i - 1, j + 1); // diagonal superior direita
    }

    private void exibeMapa(int[][] mapa) {
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                System.out.print(mapa[i][j] + " ");
            }
            System.out.println();
        }

    }

    private int[][] montaMapa() {

        System.out.println("Digite o tamanho do mapa: ");
        Scanner sc = new Scanner(System.in);
        int tamanho = sc.nextInt();
        int[][] mapa = new int[tamanho][tamanho];
        System.out.println("Digite os numeros das posições i , j do mapa");
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                mapa[i][j] = sc.nextInt();
            }
        }
        return mapa;
    }
}
