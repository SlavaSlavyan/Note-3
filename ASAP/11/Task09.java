import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Task09 {
    static final Random RAND = new Random();

    static char[][] initBoard() {
        char[][] b = new char[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                b[i][j] = '.';
        return b;
    }

    static void printBoard(char[][] b) {
        System.out.println("  1 2 3");
        for (int i = 0; i < 3; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < 3; j++) System.out.print(b[i][j] + " ");
            System.out.println();
        }
    }

    static boolean checkWin(char[][] b, char p) {
        for (int i = 0; i < 3; i++) {
            if (b[i][0] == p && b[i][1] == p && b[i][2] == p) return true;
            if (b[0][i] == p && b[1][i] == p && b[2][i] == p) return true;
        }
        return (b[0][0] == p && b[1][1] == p && b[2][2] == p) ||
               (b[0][2] == p && b[1][1] == p && b[2][0] == p);
    }

    static boolean isFull(char[][] b) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (b[i][j] == '.') return false;
        return true;
    }

    static int[] findWinningMove(char[][] b, char p) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (b[i][j] == '.') {
                    b[i][j] = p;
                    boolean win = checkWin(b, p);
                    b[i][j] = '.';
                    if (win) return new int[]{i, j};
                }
            }
        }
        return null;
    }

    static void makeBotMove(char[][] b, char bot, char human) {
        int[] move = findWinningMove(b, bot);
        if (move == null) move = findWinningMove(b, human);
        if (move == null) {
            List<int[]> free = new ArrayList<>();
            for (int i = 0; i < 3; i++)
                for (int j = 0; j < 3; j++)
                    if (b[i][j] == '.') free.add(new int[]{i, j});
            move = free.get(RAND.nextInt(free.size()));
        }
        b[move[0]][move[1]] = bot;
        System.out.println("Компьютер (" + bot + ") сходил: " + (move[0] + 1) + " " + (move[1] + 1));
    }

    static void makeHumanMove(char[][] b, char p, Scanner sc) {
        while (true) {
            System.out.print("Игрок " + p + ", введите строку и столбец (1-3): ");
            int r = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;
            if (r >= 0 && r < 3 && c >= 0 && c < 3 && b[r][c] == '.') {
                b[r][c] = p;
                break;
            }
            System.out.println("Клетка занята или неверные координаты.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Выберите режим: 1 — Два игрока, 2 — Игрок против компьютера");
        int mode = sc.nextInt();

        char[][] board = initBoard();
        char current = RAND.nextBoolean() ? 'X' : 'O';
        char humanChar = 'X', botChar = 'O';
        System.out.println("Первым ходит: " + current);

        while (true) {
            printBoard(board);
            if (mode == 2 && current == botChar) {
                makeBotMove(board, botChar, humanChar);
            } else {
                makeHumanMove(board, current, sc);
            }
            if (checkWin(board, current)) {
                printBoard(board);
                System.out.println("Победил " + (mode == 2 && current == botChar ? "компьютер (" + botChar + ")" : "игрок " + current) + "!");
                break;
            }
            if (isFull(board)) {
                printBoard(board);
                System.out.println("Ничья!");
                break;
            }
            current = (current == 'X') ? 'O' : 'X';
        }
    }
}
