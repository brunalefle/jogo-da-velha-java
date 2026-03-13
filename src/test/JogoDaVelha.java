package test;
import java.util.Scanner;


public class JogoDaVelha {

    //inicializa o tabuleiro com espaços
    static void inicializarTabuleiro(char[][] t) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                t[i][j] = ' ';
    }

    //exibe o tabuleiro
    static void exibirTabuleiro(char[][] t) {
    System.out.println("\n   [1|2|3]");
    for (int i = 0; i < 3; i++) {
        System.out.printf("[%d] %c|%c|%c%n", i + 1, t[i][0], t[i][1], t[i][2]);
        if (i < 2) System.out.println("   --|-|--");
    }
}

    //verifica vencedor
    static char verificarVencedor(char[][] t) {
        //linhas e colunas
        for (int i = 0; i < 3; i++) {
            if (t[i][0] != ' ' && t[i][0] == t[i][1] && t[i][1] == t[i][2]) return t[i][0];
            if (t[0][i] != ' ' && t[0][i] == t[1][i] && t[1][i] == t[2][i]) return t[0][i];
        }
        //diagonais
        if (t[0][0] != ' ' && t[0][0] == t[1][1] && t[1][1] == t[2][2]) return t[0][0];
        if (t[0][2] != ' ' && t[0][2] == t[1][1] && t[1][1] == t[2][0]) return t[0][2];
        return ' ';
    }

    //realiza a jogada
    static void realizarJogada(char[][] t, int linha, int coluna, char jogador) {
        if (t[linha][coluna] == ' ') {
            t[linha][coluna] = jogador;
        } else {
            System.out.println("\nPosição inválida, tente novamente.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] tab = new char[3][3];
        char jogador1, jogador2, jogadorDaVez, vencedor = ' ';
        int jogada;

        System.out.println("JOGO DA VELHA");
        inicializarTabuleiro(tab);
        exibirTabuleiro(tab);

        // símbolo do jogador 1
        do {
            System.out.print("\nEscolha o símbolo do Jogador 1 (X ou O): ");
            jogador1 = Character.toUpperCase(sc.nextLine().trim().charAt(0));
            if (jogador1 != 'X' && jogador1 != 'O')
                System.out.println("Opção inválida.");
        } while (jogador1 != 'X' && jogador1 != 'O');

        jogador2 = (jogador1 == 'X') ? 'O' : 'X';
        System.out.println("Jogador 1 será " + jogador1);
        System.out.println("Jogador 2 será " + jogador2);

        for (int i = 0; i < 9; i++) {

            if (i % 2 == 0) {
                jogadorDaVez = jogador1;
                System.out.println("\n\n[JOGADOR 1]");
            } else {
                jogadorDaVez = jogador2;
                System.out.println("\n\n[JOGADOR 2]");
            }

            // leitura da jogada
            while (true) {
                System.out.print("Escolha linha e coluna (ex: 11, 23): ");
                String in = sc.nextLine().trim();

                // valida se são dois dígitos
                if (!in.matches("\\d{2}")) {
                    System.out.println("Entrada inválida.");
                    continue;
                }

                //string p int
                jogada = Integer.parseInt(in);
                int linha = jogada / 10 - 1;
                int coluna = jogada % 10 - 1;

                // valida posição
                if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2) {
                    System.out.println("Opção inválida.");
                    continue;
                }

                // tenta jogar
                if (tab[linha][coluna] == ' ') {
                    realizarJogada(tab, linha, coluna, jogadorDaVez);
                    break;
                } else {
                    System.out.println("Casa ocupada, tente outra.");
                }
            }

            exibirTabuleiro(tab);

            vencedor = verificarVencedor(tab);
            if (vencedor != ' ') break;
        }

        if (vencedor == ' ')
            System.out.println("\nEmpate :(");
        else
            System.out.println("\nJOGADOR " + (vencedor == jogador1 ? 1 : 2) + " É O VENCEDOR!!!");

        sc.close();
    }
}