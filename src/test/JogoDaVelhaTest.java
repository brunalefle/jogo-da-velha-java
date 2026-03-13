package test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class JogoDaVelhaTest {

    private char[][] novoTabuleiro() {
        char[][] t = new char[3][3];
        JogoDaVelha.inicializarTabuleiro(t);
        return t;
    }

    @Test
    void devePermitirJogadaValidaEmCasaVazia() {
        char[][] t = novoTabuleiro();
        JogoDaVelha.realizarJogada(t, 0, 0, 'X');
        assertEquals('X', t[0][0], "A jogada válida deve marcar a casa.");
    }

    @Test
    void naoDevePermitirJogadaEmCasaOcupada() {
        char[][] t = novoTabuleiro();
        JogoDaVelha.realizarJogada(t, 0, 0, 'X');
        JogoDaVelha.realizarJogada(t, 0, 0, 'O'); // deve ser ignorada segundo sua regra
        assertEquals('X', t[0][0], "Casa ocupada não deve ser sobrescrita.");
    }

    @Test
    void deveDetectarVitoriaNaLinha0() {
        char[][] t = novoTabuleiro();
        t[0][0] = 'X'; t[0][1] = 'X'; t[0][2] = 'X';
        assertEquals('X', JogoDaVelha.verificarVencedor(t));
    }

    @Test
    void deveDetectarVitoriaNaLinha1() {
        char[][] t = novoTabuleiro();
        t[1][0] = 'O'; t[1][1] = 'O'; t[1][2] = 'O';
        assertEquals('O', JogoDaVelha.verificarVencedor(t));
    }

    @Test
    void deveDetectarVitoriaNaColuna2() {
        char[][] t = novoTabuleiro();
        t[0][2] = 'X'; t[1][2] = 'X'; t[2][2] = 'X';
        assertEquals('X', JogoDaVelha.verificarVencedor(t));
    }

    @Test
    void deveDetectarVitoriaDiagonalPrincipal() {
        char[][] t = novoTabuleiro();
        t[0][0] = 'O'; t[1][1] = 'O'; t[2][2] = 'O';
        assertEquals('O', JogoDaVelha.verificarVencedor(t));
    }

    @Test
    void deveDetectarVitoriaDiagonalSecundaria() {
        char[][] t = novoTabuleiro();
        t[0][2] = 'X'; t[1][1] = 'X'; t[2][0] = 'X';
        assertEquals('X', JogoDaVelha.verificarVencedor(t));
    }


    @Test
    void deveIndicarSemVencedorQuandoNaoHaTrinca() {
        char[][] t = novoTabuleiro();
        t[0][0] = 'X';
        t[0][1] = 'O';
        t[0][2] = 'X';
        t[1][0] = 'O';
        t[1][1] = 'X';

        assertEquals(' ', JogoDaVelha.verificarVencedor(t));
    }

    @Test
    void empateCompletoSemVencedor() {
        char[][] t = novoTabuleiro();
        /*
         * X O X
         * X O O
         * O X X
         */
        t[0][0] = 'X'; t[0][1] = 'O'; t[0][2] = 'X';
        t[1][0] = 'X'; t[1][1] = 'O'; t[1][2] = 'O';
        t[2][0] = 'O'; t[2][1] = 'X'; t[2][2] = 'X';
        assertEquals(' ', JogoDaVelha.verificarVencedor(t), "Tabuleiro cheio sem vencedor deve retornar ' '.");
    }

    @Test
    void fluxoDeJogoBasicoComVitoriaNaLinha() {
        char[][] t = novoTabuleiro();
        // X joga
        JogoDaVelha.realizarJogada(t, 0, 0, 'X');
        // O joga
        JogoDaVelha.realizarJogada(t, 1, 0, 'O');
        // X
        JogoDaVelha.realizarJogada(t, 0, 1, 'X');
        // O
        JogoDaVelha.realizarJogada(t, 1, 1, 'O');
        // X - fecha a linha
        JogoDaVelha.realizarJogada(t, 0, 2, 'X');

        assertEquals('X', JogoDaVelha.verificarVencedor(t));
    }
}
